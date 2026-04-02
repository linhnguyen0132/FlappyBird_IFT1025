

/**
 * Représente un obstacle simple dans le jeu qui ne se déplace pas
 */
public class ObstacleSimple extends Obstacle {

     /**
     * Constructeur d'un obstacle simple
     *
     * @param x La position horizontale initiale de l'obstacle
     * @param y La position verticale initiale de l'obstacle
     */
    public ObstacleSimple(double x, double y) {
        super(x, y);
    }
    /**
     * Déplace l'obstacle simple. 
     *
     * @param deltaTime Le temps écoulé depuis la dernière mise à jour en secondes.
     */
    @Override
    public void move(double deltaTime) {
        // Pour un obstacle fixe, il n'y a pas de mouvement, donc cette méthode est vide
    }
}
