

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.input.KeyCode;
import javafx.scene.text.Text;
import javafx.scene.image.Image;
import java.util.ArrayList;
import java.util.List;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;


public class GameControleur {
    private Canvas canvas;
    private GraphicsContext gc;
    private Button pause;
    private CheckBox debug;
    private Text score;
    private Ghost ghost;
    private List<Obstacle> obstacles;
    private boolean isPaused = false;
    private AnimationTimer gameLoop;
    private Partie partie;
    private BackgroundGenerator backgroundGenerator;
    private double backgroundX = 0;
    private double scrollSpeed = 120;

    private double timeSinceLastObstacle = 0;
    private int nbObs = 0;
    private boolean collision = false;

    private double pauseStartTime =0;
    private double pauseDuration = 0;

     /**
     * Constructeur pour initialiser le contrôleur du jeu.
     *
     * @param canvas Le canvas sur lequel le jeu est dessiné.
     * @param gc Le contexte graphique du canvas.
     * @param pause Le bouton pour mettre en pause/reprendre le jeu.
     * @param debug La case à cocher pour activer/désactiver le mode debug.
     * @param score Le texte affichant le score.
     * @param ghost Le fantôme contrôlé par le joueur.
     */

    public GameControleur(Canvas canvas, GraphicsContext gc, Button pause, CheckBox debug, Text score) {
        this.canvas = canvas;
        this.gc = gc;
        this.pause = pause;
        this.debug = debug;
        this.score = score;
        this.ghost = new Ghost(200);
        this.partie = new Partie();
        this.backgroundGenerator = new BackgroundGenerator();
        this.obstacles = new ArrayList<>();
    }

    /**
     * Démarre le jeu et initialise le timer pour la boucle de jeu.
     */
    public void startGame() {
        final long[] lastUpdate = {System.nanoTime()};
        ObstacleGenerator obstacleGen = new ObstacleGenerator();
        Obstacle newObstacle = obstacleGen.createObstacle(600, 200); // Position initiale des obstacles
        obstacles.add(newObstacle);

        gameLoop = new AnimationTimer() {
            @Override

            public void handle(long currentNanoTime) {
                if (isPaused) {
                    if (pauseStartTime == 0) {
                        pauseStartTime = currentNanoTime; // Enregistre le début de la pause
                    }
                    return; // Si le jeu est en pause, arrête la mise à jour
                }
        
                if (pauseStartTime != 0) {
                    // Ajuster lastUpdate en fonction du temps de pause
                    lastUpdate[0] += currentNanoTime - pauseStartTime;
                    pauseStartTime = 0; // Réinitialiser pauseStartTime
                }
        
                double deltaTime = (currentNanoTime - lastUpdate[0]) / 1_000_000_000.0;
                lastUpdate[0] = currentNanoTime; // Mettre à jour lastUpdate après calcul de deltaTime
        
                double gravity = 500;  // Ajuster la gravité pour le jeu
        
                ghost.update(deltaTime, gravity);
                obstacles.forEach(obs -> obs.move(deltaTime));
                checkObstaclePass();
        
                timeSinceLastObstacle += deltaTime;
                
                // Générer de nouveaux obstacles à chaque 3 secondes
                if(timeSinceLastObstacle >= 3) {
                    ObstacleGenerator obstacleGen = new ObstacleGenerator();
                    Obstacle newObstacle = obstacleGen.createObstacle(645, 200); 
                    obstacles.add(newObstacle);
                    timeSinceLastObstacle = 0;
                }
                
                // Vérifier s'il y a de collision seulement dans le mode normal
                for (Obstacle obs : obstacles) {
                    if (checkCollision(ghost, obs)) {
                        if (!partie.getModeDebug()) {
                            collision = true;
                            break;
                        }
                    }
                }
                
                // Réinitialiser le jeu en cas de collision ghost avec obstacle
                if (collision) {
                    resetGame(); 
                    return;
                }
                
                updateScrollSpeed();
                backgroundX -= scrollSpeed * deltaTime; // ajuster le fond en fonction du temps
                if (backgroundX <= -canvas.getWidth()) {
                    backgroundX = 0;
                }

                // Ajustement de la vitesse après le dépassement de 2 obstacles
                if(nbObs != 0 && nbObs%2 == 0){
                    scrollSpeed += 15;
                }
        
                obstacles.forEach(obs -> obs.setX(obs.getX() - (scrollSpeed * deltaTime)));

                // Dessiner le jeu
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                drawBackground();
                drawGhost();
                obstacles.forEach(GameControleur.this::drawObstacle);
        
                score.setText("Score: " + partie.getPoint());
                
                // L'obstacle disparaît quand il n'est plus visible
                obstacles.removeIf(obs -> obs.getX() + obs.getRayon() < -25);
            }
        };

        gameLoop.start();

        // Ghost saute lorsque le joueur clique sur Space 
        canvas.getScene().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.SPACE) {
                ghost.jump();
            } else if (keyEvent.getCode() == KeyCode.ESCAPE) {
                // Ferme le programme lorsque la touche Escape est pressée
                Platform.exit();
            }
        });

        // Le jeu arrête lors du clic sur bouton Pause
        pause.setOnAction(event -> {
            isPaused = !isPaused;
            pause.setText(isPaused ? "Resume" : "Pause");
            if (isPaused) {
                pauseStartTime = System.nanoTime();
                gameLoop.stop();
                
            } else {
                pauseDuration += (System.nanoTime() - pauseStartTime);
                gameLoop.start();
            }
        });


        /* 
         * Le mode debug est on lorsque la case est cochée; l'affichage dépend aussi de l'option
        */
        debug.setOnAction(event -> {
            if (debug.isSelected()) {
                partie.debugOn();
                drawDebugMode();

            } else {
                partie.debugOff();
                drawBackground();
                drawGhost();
                obstacles.forEach(GameControleur.this::drawObstacle);
            }
        });

    }

     /**
     * Dessine l'arrière-plan du jeu
     */
    private void drawBackground() {
        Image backgroundImage = backgroundGenerator.getImage();
        if (backgroundImage != null) {
            gc.drawImage(backgroundImage, backgroundX, 0, canvas.getWidth(), canvas.getHeight());
            if (backgroundX < 0) {
                gc.drawImage(backgroundImage, backgroundX + canvas.getWidth(), 0, canvas.getWidth(), canvas.getHeight());
            }
        } else {
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        }
    }

    /**
     * Dessine le ghost à l'écran
     */
    private void drawGhost() { 
        if (partie.getModeDebug()) {
            gc.setFill(Color.BLACK);
            gc.fillOval(ghost.getX() - ghost.getRayon(), ghost.getY() - ghost.getRayon(), ghost.getRayon() * 2, ghost.getRayon() * 2);
        } else {
            Image ghostImage = ghost.getImage();
            if (ghostImage != null) {
                gc.drawImage(ghostImage, ghost.getX() - ghost.getRayon(), ghost.getY() - ghost.getRayon());
            } else {
                gc.setFill(javafx.scene.paint.Color.WHITE);
                gc.fillOval(ghost.getX() - ghost.getRayon(), ghost.getY() - ghost.getRayon(), ghost.getRayon() * 2, ghost.getRayon() * 2);
            }
        }
    }

     /**
     * Dessine un obstacle à l'écran
     *
     * @param obstacle L'obstacle à dessiner
     */
    private void drawObstacle(Obstacle obstacle) {
        if (partie.getModeDebug()) {
            boolean collision = checkCollision(ghost, obstacle); // Vérifiez la collision avec le fantôme
            gc.setFill(collision ? Color.RED : Color.YELLOW);
            gc.fillOval(obstacle.getX() - obstacle.getRayon(), obstacle.getY() - obstacle.getRayon(), obstacle.getRayon() * 2, obstacle.getRayon() * 2);
        } else {
            Image obsImage = obstacle.getImage();
            if (obsImage != null) {
                double obstacleSize = obstacle.getRayon() * 2;
                gc.drawImage(obsImage, obstacle.getX() - obstacle.getRayon(), obstacle.getY() - obstacle.getRayon(), obstacleSize, obstacleSize);
            } else {
                gc.setFill(javafx.scene.paint.Color.WHITE);
                gc.fillOval(obstacle.getX() - obstacle.getRayon(), obstacle.getY() - obstacle.getRayon(), obstacle.getRayon() * 2, obstacle.getRayon() * 2);
            }
        }
    }

     /**
     * Vérifie si un obstacle a été passé par le ghost et met à jour le score si nécessaire
     */
    private void checkObstaclePass() {
        for (Obstacle obstacle : obstacles) {
            // Vérifiez si le fantôme dépasse l'obstacle
            if (ghost.getX() > obstacle.getX() + obstacle.getRayon() && !obstacle.isPassed()) {
                // Mettre à jour le score
                partie.addPoint();
                // Marquer l'obstacle comme déjà passé
                obstacle.setPassed(true);
                nbObs +=1;
            }
        }
    }

    /**
     * Met à jour la vitesse en fonction du nombre d'obstacles rencontrés
     */
    private void updateScrollSpeed() {
        double speedIncrease = 15; // Augmentation de la vitesse en pixels par seconde
        double initialSpeed = 120; // Vitesse initiale en pixels par seconde

        // Calculer la vitesse actuelle
        scrollSpeed = initialSpeed + (nbObs / 2) * speedIncrease;
    }

     /**
     * Vérifie si le ghost entre en collision avec un obstacle
     *
     * @param ghost le ghost
     * @param obstacle l'obstacle
     * @return true si une collision est détectée, sinon false
     */
    private boolean checkCollision(Ghost ghost, Obstacle obstacle) {
        double dx = ghost.getX() - obstacle.getX();
        double dy = ghost.getY() - obstacle.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        boolean isCollision = distance < (ghost.getRayon() + obstacle.getRayon());

        // En mode debug, on ne fait rien d'autre que retourner l'état de collision
        if (partie.getModeDebug()) {
            return isCollision;
        }

        // En mode normal, gérer la collision
        if (isCollision) {
            // Le code existant pour gérer la collision reste inchangé
            if (gameLoop != null) {
                gameLoop.stop();
            }

            // Message sur l'écran si collision détectée
            gc.setFill(Color.RED);
            gc.setFont(new Font("Arial", 50));
            gc.fillText("Game Over", canvas.getWidth() / 2 - 100, canvas.getHeight() / 2);

            // Délai avant que la nouvelle partie commence
            PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
            pause.setOnFinished(event -> {
                resetGame();
                if (gameLoop != null) {
                    gameLoop.start();
                }
            });
            pause.play();
        }

        return isCollision;
    }

    /**
     * Réinitialise le jeu à son état initial
     */
    private void resetGame() {
        // Réinitialser les objets du jeu
        ghost.setY(canvas.getHeight() / 2); 
        ghost.setVY(0); 
        obstacles.clear();

        // Recréer un obstacle initial
        ObstacleGenerator obstacleGen = new ObstacleGenerator();
        obstacles.add(obstacleGen.createObstacle(600, 200));

        partie.resetPoint(); // Réinitialiser le score
        timeSinceLastObstacle = 0; // Réinitialiser le compteur de temps
        isPaused = false;
        collision = false;
    }

    /**
     * Dessine le mode debug
     */
    private void drawDebugMode() {
        // Effacer l'écran pour préparer un nouveau dessin
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        drawBackground();

        // Dessiner le fantôme comme un cercle noir
        gc.setFill(Color.BLACK);
        gc.fillOval(ghost.getX() - ghost.getRayon(), ghost.getY() - ghost.getRayon(), ghost.getRayon() * 2, ghost.getRayon() * 2);

        // Dessiner les obstacles
        for (Obstacle obstacle : obstacles) {
            boolean isCollision = checkCollision(ghost, obstacle);

            if (isCollision) {
                gc.setFill(Color.RED); // Rouge s'il y a collision
            } else {
                gc.setFill(Color.YELLOW); // Jaune s'il n'y a pas collision
            }
            gc.fillOval(obstacle.getX() - obstacle.getRayon(), obstacle.getY() - obstacle.getRayon(), obstacle.getRayon() * 2, obstacle.getRayon() * 2);
        }
    }

}