

/**
 * Représente l'état et la gestion d'une partie du jeu.
 */
public class Partie {
    private int pointage; // Score actuel
    private boolean modeDebug; // Indicateur du mode debug
    private boolean collision; // Indication si une collision a eu lieu

    /**
     * Constructeur par défaut pour initialiser une nouvelle partie
     */
    public Partie() { 
        this.pointage = 0;
        this.modeDebug = false;
        this.collision = false;
    }

    /**
     * Retourne le score actuel du joueur
     *
     * @return Le score actuel
     */
    public int getPoint() {
        return this.pointage;
    }

    /**
     * Ajoute 5 points au score actuel du joueur.
     * 
     */
    public void addPoint() {
        this.pointage += 5;
    }

    /**
     * Réinitialise le score du joueur à zéro.
     */
    public void resetPoint() {
        this.pointage = 0;
    }

    /**
     * Retourne l'état du mode debug.
     *
     * @return True si le mode debug est activé, sinon false.
     */
    public boolean getModeDebug() {
        return this.modeDebug;
    }

    /**
     * Active le mode debug.
     */
    public void debugOn() {
        this.modeDebug = true;
    }

     /**
     * Désactive le mode debug.
     */
    public void debugOff() {
        this.modeDebug = false;
    }

    /**
     * Retourne l'état de la collision.
     *
     * @return True si une collision a eu lieu, sinon false.
     */
    public boolean getCollision() {
        return this.collision;
    }
    
    /**
     * Définit l'état de la collision.
     *
     * @param collision True si une collision a eu lieu, sinon false.
     */
    public void setCollision(boolean collision) {
        this.collision = collision;
    }
}
