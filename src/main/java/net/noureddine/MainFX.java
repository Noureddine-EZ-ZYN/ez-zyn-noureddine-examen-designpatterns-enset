
package net.noureddine;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import net.noureddine.model.Colis;
import net.noureddine.model.Site;
import net.noureddine.model.Troncon;

import net.noureddine.strategy.PolitiqueTarifaire;
import net.noureddine.strategy.TarifStandard;
import net.noureddine.strategy.TarifExpress;

import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.decorator.SuiviRenforce;
import net.noureddine.decorator.ManutentionSpeciale;

import net.noureddine.model.Expedition;
import net.noureddine.aspect.SecurityContext;

import java.util.HashMap;
import java.util.Map;

public class MainFX extends Application {

    // Expédition en cours
    private Expedition expedition;

    // Conserver les mêmes objets Site pour assurer la continuité
    private final Map<String, Site> sites = new HashMap<>();

    // Champs du formulaire
    private TextField txtReference;
    private TextField txtPoids;
    private TextField txtDepart;
    private TextField txtArrivee;
    private TextField txtDistance;

    private ComboBox<String> choixTarif;
    private ComboBox<String> choixRole;

    private CheckBox chkSuivi;
    private CheckBox chkManutention;

    private ListView<String> listeTroncons;

    private Label lblEtat;
    private Label lblCout;
    private Label lblMessage;

    @Override
    public void start(Stage stage) {

        // ==============================
        // TITRE
        // ==============================

        Label titre = new Label("GESTION DES EXPÉDITIONS");
        titre.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #17365D;"
        );

        // ==============================
        // INFORMATIONS DU COLIS
        // ==============================

        txtReference = new TextField();
        txtReference.setPromptText("Exemple : C001");

        txtPoids = new TextField();
        txtPoids.setPromptText("Exemple : 10");

        // ==============================
        // INFORMATIONS DU TRONÇON
        // ==============================

        txtDepart = new TextField();
        txtDepart.setPromptText("Exemple : Casablanca");

        txtArrivee = new TextField();
        txtArrivee.setPromptText("Exemple : Rabat");

        txtDistance = new TextField();
        txtDistance.setPromptText("Exemple : 100");

        // ==============================
        // STRATEGIE TARIFAIRE
        // ==============================

        choixTarif = new ComboBox<>();
        choixTarif.getItems().addAll(
                "Standard",
                "Express"
        );
        choixTarif.setValue("Standard");

        // ==============================
        // DECORATEURS
        // ==============================

        chkSuivi = new CheckBox("Suivi renforcé (+3 DH)");
        chkManutention = new CheckBox("Manutention spéciale (+7 DH)");

        // ==============================
        // ROLE UTILISATEUR
        // ==============================

        choixRole = new ComboBox<>();
        choixRole.getItems().addAll(
                "CLIENT",
                "AGENT"
        );
        choixRole.setValue("CLIENT");

        // ==============================
        // BOUTONS
        // ==============================

        Button btnAjouter = new Button("Ajouter tronçon");
        Button btnEstimer = new Button("Estimer le coût");
        Button btnExpedier = new Button("Expédier");
        Button btnLivrer = new Button("Confirmer livraison");

        // ==============================
        // LISTE ET RESULTATS
        // ==============================

        listeTroncons = new ListView<>();
        listeTroncons.setPrefHeight(150);

        lblEtat = new Label("État : PRÉPARATION");
        lblCout = new Label("Coût total : 0 DH");
        lblMessage = new Label("Bienvenue dans l'application.");

        lblEtat.setStyle("-fx-font-weight: bold;");
        lblCout.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #17365D;"
        );

        // ==============================
        // FORMULAIRE
        // ==============================

        GridPane formulaire = new GridPane();
        formulaire.setHgap(12);
        formulaire.setVgap(12);

        formulaire.addRow(0, new Label("Référence colis :"), txtReference);
        formulaire.addRow(1, new Label("Poids (kg) :"), txtPoids);
        formulaire.addRow(2, new Label("Site départ :"), txtDepart);
        formulaire.addRow(3, new Label("Site arrivée :"), txtArrivee);
        formulaire.addRow(4, new Label("Distance (km) :"), txtDistance);
        formulaire.addRow(5, new Label("Tarification :"), choixTarif);
        formulaire.addRow(6, new Label("Options :"),
                new VBox(8, chkSuivi, chkManutention));
        formulaire.addRow(7, new Label("Rôle :"), choixRole);

        // ==============================
        // ACTION 1 : AJOUTER UN TRONÇON
        // ==============================

        btnAjouter.setOnAction(event -> {

            try {

                String reference = txtReference.getText().trim();
                double poids = Double.parseDouble(txtPoids.getText());

                String nomDepart = txtDepart.getText().trim();
                String nomArrivee = txtArrivee.getText().trim();

                double distance = Double.parseDouble(txtDistance.getText());

                if (reference.isEmpty()
                        || nomDepart.isEmpty()
                        || nomArrivee.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Veuillez remplir tous les champs."
                    );
                }

                // Créer le colis une seule fois
                if (expedition == null) {

                    Colis colis = new Colis(reference, poids);

                    expedition = new Expedition(colis);

                } else {

                    // Vérifier que le colis reste le même
                    if (!expedition.getColis().getReference().equals(reference)
                            || expedition.getColis().getPoids() != poids) {

                        throw new IllegalArgumentException(
                                "Le colis est déjà créé. " +
                                        "Vous ne pouvez plus modifier sa référence ou son poids."
                        );
                    }
                }

                // Récupérer ou créer les sites
                Site depart = obtenirSite(nomDepart);
                Site arrivee = obtenirSite(nomArrivee);

                // Choisir la stratégie
                PolitiqueTarifaire politique;

                if ("Express".equals(choixTarif.getValue())) {
                    politique = new TarifExpress();
                } else {
                    politique = new TarifStandard();
                }

                // Créer le tronçon
                Troncon troncon = new Troncon(
                        depart,
                        arrivee,
                        distance,
                        politique
                );

                // Appliquer les décorateurs
                TronconTarifiable tronconFinal = troncon;

                if (chkSuivi.isSelected()) {
                    tronconFinal = new SuiviRenforce(tronconFinal);
                }

                if (chkManutention.isSelected()) {
                    tronconFinal = new ManutentionSpeciale(tronconFinal);
                }

                // Ajouter à la même expédition
                expedition.ajouterTroncon(tronconFinal);

                // Afficher dans la liste
                listeTroncons.getItems().add(
                        nomDepart + " -> " + nomArrivee
                                + " | " + distance + " km"
                                + " | " + choixTarif.getValue()
                );

                lblMessage.setText("Tronçon ajouté avec succès.");

                actualiserEtat();

                txtDepart.clear();
                txtArrivee.clear();
                txtDistance.clear();

            } catch (Exception e) {

                afficherErreur(e.getMessage());
            }
        });

        // ==============================
        // ACTION 2 : ESTIMER LE COUT
        // ==============================

        btnEstimer.setOnAction(event -> {

            try {

                verifierExpedition();

                double cout = expedition.estimerCout();

                lblCout.setText(
                        String.format("Coût total : %.2f DH", cout)
                );

                lblMessage.setText("Estimation effectuée.");

            } catch (Exception e) {

                afficherErreur(e.getMessage());
            }
        });

        // ==============================
        // ACTION 3 : EXPEDIER
        // ==============================

        btnExpedier.setOnAction(event -> {

            try {

                verifierExpedition();

                SecurityContext.setRole(choixRole.getValue());

                expedition.expedier();

                actualiserEtat();

                lblMessage.setText("Expédition effectuée avec succès.");

            } catch (Exception e) {

                afficherErreur(e.getMessage());

                actualiserEtat();

            } finally {

                SecurityContext.clear();
            }
        });

        // ==============================
        // ACTION 4 : CONFIRMER LIVRAISON
        // ==============================

        btnLivrer.setOnAction(event -> {

            try {

                verifierExpedition();

                SecurityContext.setRole(choixRole.getValue());

                expedition.confirmerLivraison();

                actualiserEtat();

                lblMessage.setText("Livraison confirmée avec succès.");

            } catch (Exception e) {

                afficherErreur(e.getMessage());

                actualiserEtat();

            } finally {

                SecurityContext.clear();
            }
        });

        // ==============================
        // ORGANISATION DE L'INTERFACE
        // ==============================

        HBox boutons = new HBox(
                10,
                btnAjouter,
                btnEstimer,
                btnExpedier,
                btnLivrer
        );

        Label lblItineraire = new Label("ITINÉRAIRE DE L'EXPÉDITION");
        lblItineraire.setStyle("-fx-font-weight: bold;");

        VBox root = new VBox(
                15,
                titre,
                new Separator(),
                formulaire,
                boutons,
                lblItineraire,
                listeTroncons,
                lblCout,
                lblEtat,
                lblMessage
        );

        root.setPadding(new Insets(20));

        root.setStyle("-fx-background-color: #F5F7FA;");

        Scene scene = new Scene(root, 850, 750);

        stage.setTitle("Gestion des expéditions");
        stage.setScene(scene);
        stage.show();
    }

    // ==============================
    // OBTENIR OU CREER UN SITE
    // ==============================

    private Site obtenirSite(String nom) {

        String cle = nom.trim().toUpperCase();

        return sites.computeIfAbsent(
                cle,
                k -> new Site(
                        k.replaceAll("[^A-Z0-9]", "_"),
                        nom.trim(),
                        "DEPOT"
                )
        );
    }

    // ==============================
    // VERIFIER L'EXISTENCE EXPEDITION
    // ==============================

    private void verifierExpedition() {

        if (expedition == null) {
            throw new IllegalStateException(
                    "Veuillez d'abord créer une expédition."
            );
        }
    }

    // ==============================
    // ACTUALISER L'ETAT
    // ==============================

    private void actualiserEtat() {

        if (expedition != null) {

            lblEtat.setText("État : " + expedition.getEtat());
        }
    }

    // ==============================
    // AFFICHER LES ERREURS
    // ==============================

    private void afficherErreur(String message) {

        lblMessage.setText("Erreur : " + message);

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Erreur");
        alert.setHeaderText("Opération impossible");
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
