

import javafx.scene.image.Image;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Génère le background pour le jeu.
 */
public class BackgroundGenerator {
    protected String path;

     /**
     * Constructeur par défaut qui initialise le chemin de le background
     */
    public BackgroundGenerator() {
        this.path = "resources/fichiersFH/bg.png";
    }

     /**
     * Retourne le background
     *
     * @return L'image du background si elle est trouvée et chargée correctement, sinon null.
     */
    public Image getImage() {
        try {
            File file = new File(path);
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
    
}
