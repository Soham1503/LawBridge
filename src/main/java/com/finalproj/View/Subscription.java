package com.finalproj.View;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.effect.DropShadow;

public class Subscription {

    Scene subScene,LawyerScene;
    Stage subStage;

    public Subscription(Stage subStage) {
        this.subStage = subStage;
    }

    public Scene creatScene() {

        VBox root = new VBox(30);
        root.setStyle("-fx-background-color: white;");
        root.setPadding(new Insets(20));

        // Top Bar
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(10, 50, 0, 50));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setSpacing(20);

        Label logo = new Label("⚖ LegalPro");
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox nav = new HBox(20);
        nav.setAlignment(Pos.CENTER_RIGHT);

        // Back Button
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        backButton.setOnAction(e -> {
            HomePage page = new HomePage(subStage);
            Scene profileScene = page.showHomePage();
            subStage.setScene(profileScene);
        });

        HBox backBox = new HBox(backButton);
        backBox.setAlignment(Pos.CENTER_RIGHT);

        VBox navWithBack = new VBox(5, nav, backBox);
        navWithBack.setAlignment(Pos.CENTER_RIGHT);

        topBar.getChildren().addAll(logo, spacer, navWithBack);

        // Title Section
        VBox titleSection = new VBox(10);
        titleSection.setAlignment(Pos.CENTER);

        Label mainTitle = new Label("Choose Your Legal Practice Plan");
        mainTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));

        Label subTitle = new Label(
                "Select the perfect subscription plan that fits your legal practice needs and budget");
        subTitle.setFont(Font.font("Arial", 16));
        subTitle.setTextFill(Color.GRAY);

        titleSection.getChildren().addAll(mainTitle, subTitle);

        // Pricing Cards
        HBox cards = new HBox(30);
        cards.setAlignment(Pos.CENTER);

        VBox freeCard = createPlanCard("Free Access", "₹0\nForever",
                new String[]{
                        "✖ No Case Access", "✔ No Query Support", "✖ No Client Contact",
                        "✖ No Document Management", "✔ Basic Profile"
                },
                "Current Plan", true);

        VBox premiumCard = createPlanCard("Premium", "₹799\n3 months",
                new String[]{
                        "✔ Case Access", "✔ Query Support", "✔ Client Contact",
                        "✔ Document Management", "✔ Email Support"
                },
                "Choose Premium", false);

        VBox ultraCard = createPlanCard("Ultra Pro", "₹2,499\n12 months",
                new String[]{
                        "✔ Unlimited Case Access", "✔ Priority Query Support", "✔ Advanced Client Management",
                        "✔ Document Management", "✔ 24/7 Phone Support", "✔ Analytics & Reports"
                },
                "Choose Ultra Pro", false);

        cards.getChildren().addAll(freeCard, premiumCard, ultraCard);

        // Comparison Section
        VBox compareSection = new VBox(10);
        compareSection.setAlignment(Pos.CENTER);

        Label compareTitle = new Label("Compare All Features");
        compareTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        GridPane featureGrid = new GridPane();
        featureGrid.setVgap(10);
        featureGrid.setHgap(40);
        featureGrid.setAlignment(Pos.CENTER);

        featureGrid.add(new Label("Features"), 0, 0);
        featureGrid.add(new Label("Free"), 1, 0);
        featureGrid.add(new Label("Premium"), 2, 0);
        featureGrid.add(new Label("Ultra Pro"), 3, 0);

        String[][] features = {
                {"Case Access", "✖", "✔", "✔"},
                {"Query Support", "✖", "✔", "✔"},
                {"Client Contact", "✖", "✔", "✔"},
                {"Document Management", "✖", "✔", "✔"}
        };

        for (int i = 0; i < features.length; i++) {
            for (int j = 0; j < features[i].length; j++) {
                featureGrid.add(new Label(features[i][j]), j, i + 1);
            }
        }

        compareSection.getChildren().addAll(compareTitle, featureGrid);

        // Footer
        VBox footer = new VBox();
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(40, 0, 20, 0));
        footer.setStyle("-fx-background-color: #f4f4f4;");

        Label footerText = new Label("© 2025 LegalPro. All rights reserved.");
        footerText.setFont(Font.font("Arial", 14));

        footer.getChildren().add(footerText);

        // Final Layout
        root.getChildren().addAll(topBar, titleSection, cards, compareSection, footer);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 1550, 800);
        subStage.setTitle("LegalPro - Pricing");
        subStage.setScene(scene);
        subStage.show();
        return scene;
    }

    private VBox createPlanCard(String title, String price, String[] features, String buttonText, boolean isCurrent) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(260);
        card.setStyle(
                "-fx-background-color: white; -fx-border-color: #ddd; -fx-border-radius: 10; -fx-background-radius: 10;");
        card.setAlignment(Pos.TOP_CENTER);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label priceLabel = new Label(price);
        priceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        priceLabel.setTextFill(Color.DARKBLUE);

        VBox featureList = new VBox(5);
        for (String feature : features) {
            Label featureLabel = new Label(feature);
            featureLabel.setFont(Font.font("Arial", 14));
            featureList.getChildren().add(featureLabel);
        }

        Button button = new Button(buttonText);
        button.setFont(Font.font("Arial", 14));
        button.setStyle("-fx-background-color: " + (isCurrent ? "#cccccc" : "#1f1f1f") + "; -fx-text-fill: white;");
        button.setPrefWidth(160);

        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #444444; -fx-text-fill: white;"));
        button.setOnMouseExited(e -> button
                .setStyle("-fx-background-color: " + (isCurrent ? "#cccccc" : "#1f1f1f") + "; -fx-text-fill: white;"));

        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent arg0) {
                if (!isCurrent) {
                    initializeLawyerLoginPage();
                } else {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Current Plan");
                    alert.setHeaderText(null);
                    alert.setContentText("You are already subscribed to this plan.");
                    alert.showAndWait();
                    initializeLawyerLoginPage(); // also redirect for "Current Plan"
                }
            }
        });

        // Hover effect
        card.setOnMouseEntered(e -> {
            card.setTranslateY(-5);
            card.setScaleX(1.02);
            card.setScaleY(1.02);
            card.setEffect(new DropShadow(12, Color.GRAY));
            card.setStyle(
                    "-fx-background-color: #f9f9f9; -fx-border-color: #999; -fx-border-radius: 10; -fx-background-radius: 10;");
        });

        card.setOnMouseExited(e -> {
            card.setTranslateY(0);
            card.setScaleX(1.0);
            card.setScaleY(1.0);
            card.setEffect(null);
            card.setStyle(
                    "-fx-background-color: white; -fx-border-color: #ddd; -fx-border-radius: 10; -fx-background-radius: 10;");
        });

        card.getChildren().addAll(titleLabel, priceLabel, featureList, button);
        return card;
    }

    private void initializeLawyerLoginPage() {
        LawyerLogin form = new LawyerLogin(subStage);
        LawyerScene = form.createScene();
        subStage.setScene(LawyerScene);
    }
}
