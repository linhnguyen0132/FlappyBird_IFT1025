

import java.util.Random;

/**
 * Représente un obstacle quantique dans le jeu qui se téléporte de manière aléatoire
 * à des intervalles réguliers.
 */
public class ObstacleQuantique extends Obstacle{
    private long lastTeleportTime;

    /**
     * Constructeur d'un obstacle quantique
     *
     * @param x La position horizontale initiale de l'obstacle
     * @param y La position verticale initiale de l'obstacle
     */
    public ObstacleQuantique(double x, double y) {
        super(x, y);
        this.lastTeleportTime = System.currentTimeMillis();
    }

    /**
     * Déplace l'obstacle quantique en effectuant une téléportation aléatoire
     * toutes les 0.2 secondes.
     *
     * @param deltaTime Le temps écoulé depuis la dernière mise à jour en secondes.
     */
    @Override
    public void move(double deltaTime) {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastTeleportTime >= 200) {  // 0.2 secondes
            Random random = new Random();
            this.x += random.nextInt(61) - 30; // -30 à 30
            this.y += random.nextInt(61) - 30; // -30 à 30
            lastTeleportTime = currentTime;
        }
    }
}
