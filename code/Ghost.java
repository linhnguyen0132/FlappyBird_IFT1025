

import javafx.scene.image.Image;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Ghost {
    private double x, y;
    private double vx, vy;
    private final double rayon = 30;
    private final double max_vy = 300;
    private final double jump_vy = -300;
    private String pathIcone = "resources/fichiersFH/ghost.png";
    private boolean isPaused;

    /**
     * Constructeur de la classe Ghost.
     *
     * @param y La position verticale initiale du fantôme
     */
    public Ghost(double y){
        this.x = 320; // Position horizontale fixe
        this.y = y; // Position verticale
        this.vx = 120; // Vitesse horizontale 
        this.vy = 0; // Vitesse verticale initiale
    }

    /**
     * Retourne la position horizontale du fantôme
     *
     * @return La position horizontale du fantôme
     */
    public double getX(){
        return this.x;
    }

     /**
     * Retourne la position verticale du fantôme
     *
     * @return La position verticale du fantôme
     */
    public double getY(){
        return this.y;
    }

    /**
     * Modifie la position verticale du fantôme
     *
     * @param y La nouvelle position verticale du fantôme
     */
    public void setY(double y){
        this.y = y;
    }

    /**
     * Modifie la vitesse verticale du fantôme.
     *
     * @param vy La nouvelle vitesse verticale du fantôme
     */
    public void setVY(double vy){
        this.vy = vy;
    }

    /**
     * Retourne le rayon du fantôme.
     *
     * @return Le rayon du fantôme
     */
    public double getRayon(){
        return this.rayon;
    }

    /**
     * Retourne le chemin de l'icône du fantôme.
     *
     * @return Le chemin de l'icône du fantôme
     */
    public String getPath(){
        return this.pathIcone;
    }

    /**
     * Modifie l'état de pause du fantôme.
     *
     * @param paused True si le jeu est en pause, sinon false
     */
    public void setPaused(boolean paused) {
        this.isPaused = paused;
    }


    /**
     * Met à jour la position et la vitesse du fantôme en fonction du temps écoulé et de la gravité.
     *
     * @param deltaTime Le temps écoulé depuis la dernière mise à jour (en secondes)
     * @param gravity La valeur de la gravité appliquée au fantôme
     */
    public void update(double deltaTime, double gravity){
        if (this.isPaused) {
            return;
        }
        // mise à jour des vitesses et positions comme précédemment
        this.vy += gravity * deltaTime;

        // limites de la vitesse verticale
        if (this.vy > max_vy){
            this.vy = max_vy;
        }
        if (this.vy < (-max_vy)){
            this.vy = -max_vy;
        }

        //this.x += this.vx * deltaTime;
        this.y += this.vy * deltaTime;

        // gestion de rebonds
        if (this.y - rayon < 0){
            this.y = rayon;
            this.vy = -this.vy;

        } else if (this.y + rayon > 400){
            this.y = 400 - rayon;
            this.vy = -this.vy;
        }

    }


    /**
     * Retourne l'image de l'icône du fantôme.
     *
     * @return L'image de l'icône du fantôme, ou null si l'image ne peut pas être chargée
     */
    public Image getImage() {
        //System.out.println(pathIcone);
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
     * Fait sauter le fantôme en appliquant une impulsion verticale.
     */
    public void jump() {
        vy = jump_vy;
    }
}
