
import javafx.scene.image.Image;
import java.util.Random;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Représente un obstacle dans le jeu. Les obstacles ont une position, une taille, un chemin d'image et peuvent être marqués comme passés ou en pause
 */
public abstract class Obstacle {
    protected double x, y;
    protected int rayon;
    protected String pathIcone;
    protected boolean isPassed = false;
    protected boolean isPaused = false;

    /**
     * Constructeur d'un obstacle avec une position initiale et une taille générée aléatoirement
     *
     * @param x La position horizontale de l'obstacle
     * @param y La position verticale de l'obstacle
     */
    public Obstacle(double x, double y) {
        this.x = x;
        this.y = y;
        this.rayon = genRayon();
        this.pathIcone = generatePathIcon(); // Générer le chemin d'image ici
    }

    /**
     * Génère le chemin de l'image de l'obstacle de manière aléatoire
     *
     * @return Le chemin de l'image de l'obstacle
     */
    private String generatePathIcon() {
        Random random = new Random();
        int num = random.nextInt(27); // Génère un nombre entre 0 et 26 inclus
        return "resources/fichiersFH/obstacles/" + num + ".png"; // Retourne le chemin d'image
    }


    /**
     * Obtient la position horizontale de l'obstacle
     *
     * @return La position horizontale de l'obstacle
     */
    public double getX() { 
        return this.x; 
    }

    /**
     * Obtient la position verticale de l'obstacle
     *
     * @return La position verticale de l'obstacle
     */
    public double getY() { 
        return this.y; 
    }
    
     /**
     * Obtient le rayon de l'obstacle.
     *
     * @return Le rayon de l'obstacle.
     */
    public double getRayon() { 
        return this.rayon; 
    }
    
     /**
     * Obtient le chemin de l'image de l'obstacle.
     *
     * @return Le chemin de l'image de l'obstacle.
     */
    public String getPathIcone() { 
        return this.pathIcone; 
    }

    /**
     * Définit la position horizontale de l'obstacle.
     *
     * @param x La nouvelle position horizontale de l'obstacle.
     */
    public void setX(double x) { 
        this.x = x; 
    }

     /**
     * Définit la position verticale de l'obstacle.
     *
     * @param y La nouvelle position verticale de l'obstacle.
     */
    public void setY(double y) { 
        this.y = y; 
    }

    /**
     * Définit l'état de pause de l'obstacle.
     *
     * @param paused true si l'obstacle est en pause, false sinon.
     */
    public void setPaused(boolean paused) {
        this.isPaused = paused;
    }

     /**
     * Vérifie si l'obstacle a été passé.
     *
     * @return Vrai si l'obstacle a été passé, faux sinon.
     */
    public boolean isPassed(){
        return this.isPassed;
    }

    /**
     * Définit si l'obstacle a été passé.
     *
     * @param passed Vrai si l'obstacle a été passé, faux sinon.
     */
    public void setPassed(boolean passed){
        this.isPassed = passed;
    }

    /**
     * Obtient l'image de l'obstacle à partir du chemin spécifié.
     *
     * @return L'image de l'obstacle, ou null si l'image ne peut pas être chargée.
     */
    public Image getImage() {
        //System.out.println(this.pathIcone);
        try {
            File file = new File(pathIcone);
            if (!file.exists()) {
                System.err.println("Le fichier n'existe pas : " + file.getAbsolutePath());
                return null;
            }
            FileInputStream fis = new FileInputStream(file);
            return new Image(fis);
        } catch (FileNotFoundException e) {
            System.err.println("Erreur lors du chargement de l'image : " + e.getMessage());
            return null;
        }
    }

     /**
     * Génère un rayon aléatoire pour l'obstacle.
     *
     * @return Le rayon aléatoire de l'obstacle.
     */
    public int genRayon(){
        Random random = new Random();
        int rayon = 10 + random.nextInt(36);
        return rayon;
    }
    /**
     * Méthode abstraite pour déplacer l'obstacle. Cette méthode doit être implémentée dans les sous-classes spécifiques.
     *
     * @param deltaTime Le temps écoulé depuis la dernière mise à jour.
     */
    public abstract void move(double deltaTime);
}
