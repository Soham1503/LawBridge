package com.finalproj.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.*;

public class SOS {

    Scene sosScene;
    Stage sosStage;

    public SOS(Stage sosStage) {
        this.sosStage = sosStage;
    }

    public Scene creatScene() {

        VBox root = new VBox(30);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f9f9fb;");

        // Top Bar
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(10, 40, 0, 40));
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label logo = new Label("📞 Emergency SOS");
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        logo.setTextFill(Color.web("#13315C"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Back button
        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Arial", 13));
        backBtn.setStyle("-fx-background-color: #13315C; -fx-text-fill: #fbfcfdff;");
        backBtn.setOnMouseEntered(e -> backBtn.setStyle("-fx-background-color: #06129aff; -fx-text-fill: #f7f8faff;"));
        backBtn.setOnMouseExited(e -> backBtn.setStyle("-fx-background-color: #0a66c2; -fx-text-fill: #f3f5f8ff;"));
        backBtn.setOnAction(e -> {
            HomePage home = new HomePage(sosStage);
            Scene homeScene = home.showHomePage();
            sosStage.setScene(homeScene);
        });

        topBar.getChildren().addAll(logo, spacer, backBtn);

        // Title
        VBox titleSection = new VBox(10);
        titleSection.setAlignment(Pos.CENTER);

        Label mainTitle = new Label("Emergency SOS Services");
        mainTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 26));
        mainTitle.setTextFill(Color.web("#102542"));

        Label subTitle = new Label("Quick access to emergency services when you need them most");
        subTitle.setFont(Font.font("Arial", 14));
        subTitle.setTextFill(Color.GRAY);

        Label featureIcons = new Label("• 🕑 24/7 Available   • ⚡ Instant Response");
        featureIcons.setFont(Font.font("Arial", 12));
        featureIcons.setTextFill(Color.GRAY);

        titleSection.getChildren().addAll(mainTitle, subTitle, featureIcons);

        // Emergency Services Section
        VBox servicesSection = new VBox(20);
        servicesSection.setAlignment(Pos.CENTER);

        Label emergencyLabel = new Label("Emergency Services");
        emergencyLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        emergencyLabel.setTextFill(Color.web("#13315C"));

        HBox services = new HBox(20);
        services.setAlignment(Pos.CENTER);

        services.getChildren().addAll(
                createServiceCard("🚓", "Police Emergency", "Immediate police assistance for emergencies and crimes", "Call Police"),
                createServiceCard("🚑", "Medical Emergency", "Ambulance and medical emergency services", "Call Medical"),
                createServiceCard("🚗", "Highway Assistance", "Roadside assistance and highway emergency services", "Call Highway"),
                createServiceCard("📞", "Crisis Support", "Mental health crisis and suicide prevention hotlines", "Call Crisis Line")
        );

        servicesSection.getChildren().addAll(emergencyLabel, services);

        // Quick Contacts Section
        VBox quickContactSection = new VBox(20);
        quickContactSection.setAlignment(Pos.CENTER);

        Label contactLabel = new Label("Quick Contact Numbers");
        contactLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        contactLabel.setTextFill(Color.web("#13315C"));

        HBox contactCards = new HBox(20);
        contactCards.setAlignment(Pos.CENTER);

        contactCards.getChildren().addAll(
                createContactCard("📞 Emergency", "112", "All emergencies • Police, Fire, Medical"),
                createContactCard("☣ Poison Control", "1-800-222-1222", "24/7 poison emergency hotline"),
                createContactCard("💬 Crisis Text Line", "Text HOME to 741741", "24/7 crisis support via text")
        );

        quickContactSection.getChildren().addAll(contactLabel, contactCards);

        // Footer
        VBox footer = new VBox();
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(30, 0, 20, 0));
        footer.setStyle("-fx-background-color: #e8ecf4;");
        Label footerText = new Label("© 2025 Emergency SOS. All rights reserved.");
        footerText.setFont(Font.font("Arial", 12));
        footerText.setTextFill(Color.GRAY);
        footer.getChildren().add(footerText);

        root.getChildren().addAll(topBar, titleSection, servicesSection, quickContactSection, footer);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #f9f9fb;");

        sosScene = new Scene(scrollPane, 1550, 800);
        sosStage.setTitle("Emergency SOS - Dashboard");
        sosStage.setScene(sosScene);
        sosStage.show();
        return sosScene;
    }

    private VBox createServiceCard(String icon, String title, String desc, String buttonText) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefWidth(200);
        card.setStyle("-fx-border-color: #d3d3d3; -fx-border-radius: 10; -fx-background-radius: 10; -fx-background-color: #ffffff;");
        card.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.1)));

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(28));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.web("#13315C"));

        Label descLabel = new Label(desc);
        descLabel.setFont(Font.font("Arial", 12));
        descLabel.setTextFill(Color.GRAY);
        descLabel.setWrapText(true);
        descLabel.setAlignment(Pos.CENTER);

        Button actionBtn = new Button(buttonText);
        stylePrimaryButton(actionBtn);

        actionBtn.setOnAction(e -> {
            switch (buttonText) {
                case "Call Police":
                    showFloatingPopup("Police Emergency", "Call", "100");
                    break;
                case "Call Medical":
                    showFloatingPopup("Medical Emergency", "Call", "108");
                    break;
                case "Call Highway":
                    showFloatingPopup("Highway Helpline", "Call", "1073");
                    break;
                case "Call Crisis Line":
                    showFloatingPopup("Mental Health Support", "Call", "9152987821");
                    break;
            }
        });

        card.getChildren().addAll(iconLabel, titleLabel, descLabel, actionBtn);
        return card;
    }

    private void showFloatingPopup(String title, String actionText, String number) {
        Stage popup = new Stage();
        popup.initStyle(StageStyle.UNDECORATED);
        popup.initModality(Modality.WINDOW_MODAL);
        popup.initOwner(sosStage);

        VBox box = new VBox(20);
        box.setPadding(new Insets(30));
        box.setAlignment(Pos.CENTER);
        box.setPrefSize(320, 220);
        box.setStyle("-fx-background-color: #acd9ffff; -fx-background-radius: 20;");
        
        DropShadow shadow = new DropShadow();
        shadow.setOffsetY(4);
        shadow.setRadius(10);
        shadow.setColor(Color.rgb(0, 0, 0, 0.3));
        box.setEffect(shadow);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titleLabel.setTextFill(Color.web("#102542"));

        Label actionLabel = new Label(actionText + ":");
        actionLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

        Label numberLabel = new Label(number);
        numberLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 28));
        numberLabel.setTextFill(Color.DARKRED);

        Button closeBtn = new Button("Close");
        stylePrimaryButton(closeBtn);
        closeBtn.setOnAction(e -> popup.close());

        box.getChildren().addAll(titleLabel, actionLabel, numberLabel, closeBtn);

        Scene popupScene = new Scene(box);
        popup.setScene(popupScene);

        double centerX = sosStage.getX() + sosStage.getWidth() / 2 - box.getPrefWidth() / 2;
        double centerY = sosStage.getY() + sosStage.getHeight() / 2 - box.getPrefHeight() / 2;
        popup.setX(centerX);
        popup.setY(centerY);

        popup.show();
    }

    private VBox createContactCard(String title, String phone, String desc) {
        VBox card = new VBox(8);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setPrefWidth(250);
        card.setStyle("-fx-border-color: #d3d3d3; -fx-border-radius: 10; -fx-background-radius: 10; -fx-background-color: #ffffff;");
        card.setEffect(new DropShadow(4, Color.rgb(0, 0, 0, 0.05)));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.web("#13315C"));

        Label phoneLabel = new Label(phone);
        phoneLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        phoneLabel.setTextFill(Color.web("#0a66c2"));

        Label descLabel = new Label(desc);
        descLabel.setFont(Font.font("Arial", 12));
        descLabel.setTextFill(Color.GRAY);
        descLabel.setWrapText(true);
        descLabel.setAlignment(Pos.CENTER);

        card.getChildren().addAll(titleLabel, phoneLabel, descLabel);
        return card;
    }

    private void stylePrimaryButton(Button btn) {
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setStyle("-fx-background-color: #0a66c2; -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 6 20 6 20;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #004182; -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 6 20 6 20;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #0a66c2; -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 6 20 6 20;"));
    }
}
