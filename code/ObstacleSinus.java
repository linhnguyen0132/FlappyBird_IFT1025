

/**
 * Représente un obstacle qui se déplace de manière sinusoidale dans le jeu
 */
public class ObstacleSinus extends Obstacle {
    private double initialY;
    private double startTime;

    /**
     * Constructeur d'un obstacle sinusoidal
     *
     * @param x La position horizontale initiale de l'obstacle
     * @param y La position verticale initiale de l'obstacle
     */
    public ObstacleSinus(double x, double y) {
        super(x, y);
        this.initialY = y;
        this.startTime = System.currentTimeMillis(); // Enregistrer le temps de départ
    }

    /**
     * Met à jour la position de l'obstacle selon une fonction sinusoidale.
     *
     * @param deltaTime Le temps écoulé depuis la dernière mise à jour en secondes.
     */
    @Override
    public void move(double deltaTime) {
        double amplitude = 50;
        double frequency = 2 * Math.PI / 3; // Cycle tous les 3 secondes
        // Calculer le temps écoulé depuis le début
        double elapsedTime = (System.currentTimeMillis() - startTime) / 1000.0;
        // Calculer la nouvelle position Y en utilisant la fonction sinus
        this.y = initialY + amplitude * Math.sin(frequency * elapsedTime);
    }
}
