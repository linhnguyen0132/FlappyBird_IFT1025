

import java.util.Random;

/**
 * Génère des obstacles pour le jeu avec différents types de mouvements.
 */
public class ObstacleGenerator {

    private String mvType;
    private static final String SIMPLE = "SIMPLE";
    private static final String SINUS = "SINUS";
    private static final String QUANTIQUE = "QUANTIQUE";

     /**
     * Constructeur par défaut qui initialise le type de mouvement de l'obstacle.
     */
    public ObstacleGenerator() {
        genMvType();
    }

     /**
     * Génère aléatoirement le type de mouvement de l'obstacle.
     * Les types possibles sont SIMPLE, SINUS, et QUANTIQUE.
     */
    private void genMvType() {
        Random random = new Random();
        int type = random.nextInt(3);

        switch (type) {
            case 0:
            //System.out.println("Simple");
                this.mvType = SIMPLE;
                break;
            case 1:
            //System.out.println("Sinus");
                this.mvType = SINUS;
                break;
            case 2:
            //System.out.println("Quantique");
                this.mvType = QUANTIQUE;
                break;
            default:
                throw new IllegalStateException("Unexpected value gen type: " + type);
        }
    }

    /**
     * Crée un obstacle en fonction du type de mouvement généré
     *
     * @param x La position x de l'obstacle
     * @param y La position y de l'obstacle
     * @return L'obstacle créé selon le type de mouvement généré
     * @throws IllegalStateException Si le type de mouvement n'est pas initialisé ou est inconnu
     */
    public Obstacle createObstacle(double x, double y) {
        if (mvType == null) {
            throw new IllegalStateException("mvType is not initialized");
        }

        switch (mvType) {
            case SIMPLE:
                //System.out.println("Simple");
                return new ObstacleSimple(x, y);

            case SINUS:
                //System.out.println("Sinus");
                return new ObstacleSinus(x, y);
            
            case QUANTIQUE:
                //System.out.println("Quantique");
                return new ObstacleQuantique(x, y);

            default:
                throw new IllegalStateException("Unexpected value creation : " + mvType);
        }
    }
}
