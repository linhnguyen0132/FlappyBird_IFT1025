
// Auteurs: Thi Ngoc Linh Nguyen et Kotchami Rotimi Emery Adjile
// Le projet est remis en retard, car je pensais que dimanche est le 10 août... 
// Mon coéquipier vous a partagé une vidéo pour le fonctionnement de notre programme la date de la remise
// J'ai inclus aussi une vidéo du fonctionnement du programme sur ma machine au cas des problèmes avec le TP1

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class FlappyGhost extends Application {

     /**
     * Point d'entrée de l'application.
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Création du canvas pour le dessin du jeu
        Canvas canvas = new Canvas(640, 400);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Création des contrôles de l'interface utilisateur
        Button pause = new Button("Pause");
        CheckBox debug = new CheckBox("Mode debug");
        Text score = new Text("Score: ");

         // Configuration du menu des options
        HBox info = new HBox();
        info.setAlignment(Pos.CENTER);
        info.setSpacing(10);
        info.setPadding(new Insets(10));
        info.getChildren().addAll(pause, debug, score);

        // Configuration de la fenêtre du jeu
        BorderPane root = new BorderPane();
        Scene scene = new Scene(root, 640, 440);

        root.setCenter(canvas);
        root.setBottom(info);

        
        primaryStage.setScene(scene);
        primaryStage.setTitle("Flappy Ghost");
        primaryStage.setResizable(false);
        primaryStage.show();

        // Création du contrôleur et démarre un nouvelle partie
        GameControleur controller = new GameControleur(canvas, gc, pause, debug, score);
        controller.startGame();

        Platform.runLater(() -> {
            canvas.requestFocus();
        });

        scene.setOnMouseClicked((event) -> {
            canvas.requestFocus();
        });
    }
}
