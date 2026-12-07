package net.noureddine;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) {

        // Titre
        Label titre = new Label("Gestion des expéditions");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // Informations du colis
        Label lblReference = new Label("Référence du colis :");
        TextField txtReference = new TextField();
        txtReference.setPromptText("Exemple : C001");

        Label lblPoids = new Label("Poids (kg) :");
        TextField txtPoids = new TextField();
        txtPoids.setPromptText("Exemple : 10");

        // Itinéraire
        Label lblDepart = new Label("Site de départ :");
        TextField txtDepart = new TextField();

        Label lblArrivee = new Label("Site d'arrivée :");
        TextField txtArrivee = new TextField();

        Label lblDistance = new Label("Distance (km) :");
        TextField txtDistance = new TextField();

        // Boutons
        Button btnAjouter = new Button("Ajouter le tronçon");
        Button btnEstimer = new Button("Estimer le coût");
        Button btnExpedier = new Button("Expédier");
        Button btnLivrer = new Button("Confirmer livraison");

        // Résultat
        Label resultat = new Label("État : Préparation");
        Label cout = new Label("Coût : 0 DH");

        // Organisation
        GridPane formulaire = new GridPane();
        formulaire.setHgap(10);
        formulaire.setVgap(12);

        formulaire.addRow(0, lblReference, txtReference);
        formulaire.addRow(1, lblPoids, txtPoids);
        formulaire.addRow(2, lblDepart, txtDepart);
        formulaire.addRow(3, lblArrivee, txtArrivee);
        formulaire.addRow(4, lblDistance, txtDistance);

        HBox boutons = new HBox(10,
                btnAjouter,
                btnEstimer,
                btnExpedier,
                btnLivrer
        );

        VBox root = new VBox(20,
                titre,
                formulaire,
                boutons,
                cout,
                resultat
        );

        root.setStyle("-fx-padding: 25px;");

        Scene scene = new Scene(root, 750, 450);

        stage.setTitle("Application de gestion logistique");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}