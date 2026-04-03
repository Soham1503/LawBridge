package com.finalproj.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class AboutUsPage {

    Scene AUScene;
    Stage AUStage;

    public AboutUsPage(Stage AUStage) {
        this.AUStage = AUStage;
    }

    public Scene createScene() {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        VBox content = new VBox(30);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(40));
        content.setMaxWidth(screenBounds.getWidth() * 0.85);

        // Title
        Text title = new Text("About Us");
        title.setFont(Font.font("Brush Script MT", FontWeight.BOLD, 60));
        title.setFill(Color.web("#2249a2ff"));
        title.setEffect(new DropShadow(10, Color.LIGHTGRAY));

        // Core2Web + Shashi Sir Logos
        HBox logosBox = new HBox(80);
        logosBox.setAlignment(Pos.CENTER);
        logosBox.setPadding(new Insets(0, 0, 0, 40));
        logosBox.getChildren().addAll(
                createImageCard("Assets/Images/Core2web.png", "Core2Web"),
                createImageCard("Assets/Images/ShashiSirMobile.png", "Shashi Sir")
        );

        // Team Card
        HBox teamCardBox = new HBox(createCard(
                "Team Members",
                "• Team Leader: Parth Narewadikar\n" +
                        "• Team Members: Tushar Gund and Prathamesh Shelar\n\n" +
                        "Together, we collaborated on everything from planning, UI/UX design, and JavaFX-based development to backend integration and user experience — applying what we learned at Core2Web."
        ));
        teamCardBox.setAlignment(Pos.CENTER);
        teamCardBox.setPadding(new Insets(0, 0, 0, 40));

        // Team Photos
        HBox bottomImages = new HBox(60,
                createBottomImageCard("Assets/Images/WhatsApp Image 2025-07-26 at 15.43.49_4e236f22.jpg", "Parth Narewadikar"),
                createBottomImageCard("Assets/Images/WhatsApp Image 2025-07-26 at 13.29.05_e4a0abc7.jpg", "Tushar Gund"),
                createBottomImageCard("Assets/Images/1f49940d-bd87-496b-afa1-a6dbd1f1364a.jpeg", "Prathamesh Shelar")
        );
        bottomImages.setAlignment(Pos.CENTER);
        bottomImages.setPadding(new Insets(0, 0, 0, 40));

        // LawBridge Card
        HBox lawBridgeCardBox = new HBox(createCard("About LawBridge",
                "LawBridge is a JavaFX-based desktop application designed to streamline the interaction between users and legal professionals. " +
                        "It provides a modern, user-friendly interface where users can file incident reports and select lawyers. The system supports " +
                        "different roles like users, lawyers, and NGOs, each with dedicated dashboards and workflows."));
        lawBridgeCardBox.setAlignment(Pos.CENTER);
        lawBridgeCardBox.setPadding(new Insets(0, 0, 0, 40));

        // Tech Stack
        HBox techCardBox = new HBox(createCard("⚙️ Technology Stack",
                "Frontend: JavaFX \n" +
                        "Backend (implied): Firebase (for auth & data handling)\n" +
                        "Tools Used: Scene Builder (optional), Java SDK, IntelliJ, Firebase SDK"));
        techCardBox.setAlignment(Pos.CENTER);
        techCardBox.setPadding(new Insets(0, 0, 0, 40));

        // Objectives
        HBox objCardBox = new HBox(createCard("✅ Project Objectives",
                "• Simplify legal help access for citizens.\n" +
                        "• Provide structured tools for lawyers to manage client cases.\n" +
                        "• Improve communication and efficiency in legal service delivery."));
        objCardBox.setAlignment(Pos.CENTER);
        objCardBox.setPadding(new Insets(0, 0, 0, 40));

        // Acknowledgment
        HBox thanksCardBox = new HBox(createCard("Acknowledgement",
                "We’re incredibly grateful for the guidance and support provided by the amazing faculty at Core2Web.\n\n" +
                        "A special mention goes to Shashi Sir, whose teaching style, deep technical knowledge, and constant encouragement have truly inspired us. " +
                        "The entire teaching team is approachable, enthusiastic, and genuinely invested in helping students grow.\n\n" +
                        "As part of our project journey, we were also assigned a dedicated mentor – Mohit Ingale – whose feedback and support helped shape our ideas and execution. " +
                        "His mentorship kept our team motivated and on the right track throughout the development process.\n\n" +
                        "Core2Web isn't just a class – it’s a community of learners and mentors who empower you to achieve your goals in the tech world."));
        thanksCardBox.setAlignment(Pos.CENTER);
        thanksCardBox.setPadding(new Insets(0, 0, 0, 40));

        // Back Button
        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        backBtn.setStyle(
                "-fx-background-color: #24286eff;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 8 24;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 6, 0, 0, 2);"
        );
        backBtn.setOnAction(e -> {
            HomePage home = new HomePage(AUStage);
            AUStage.setScene(home.showHomePage());
        });

        // Assemble all
        content.getChildren().addAll(
                title,
                logosBox,
                teamCardBox,
                bottomImages,
                lawBridgeCardBox,
                techCardBox,
                objCardBox,
                thanksCardBox,
                backBtn
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        StackPane root = new StackPane(scrollPane);
        root.setStyle("-fx-background-color: #D6F2FF;"); // Sky blue background

        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }

    private VBox createCard(String heading, String body) {
        Text headingText = new Text(heading);
        headingText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        headingText.setFill(Color.web("#2F3C7E"));
        

        Text bodyText = new Text(body);
        bodyText.setFont(Font.font("Segoe UI", 15));
        bodyText.setFill(Color.web("#333"));
        bodyText.setWrappingWidth(800);

        VBox card = new VBox(10, headingText, bodyText);
        card.setPadding(new Insets(20, 20, 20, 30)); // Top, Right, Bottom, Left
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0.3, 0, 2);");
        card.setOnMouseEntered(e -> card.setStyle("-fx-background-color: #f0f8ff; -fx-background-radius: 12; -fx-border-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.4, 0, 4);"));
        card.setOnMouseExited(e -> card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0.3, 0, 2);"));
card.setPadding(new Insets(20, 20, 20, 50)); // Top, Right, Bottom, Left
        return card;
    }

    private VBox createImageCard(String imagePath, String label) {
        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/" + imagePath.replace("\\", "/")));
        } catch (Exception e) {
            image = new Image("https://via.placeholder.com/100");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(160);
        imageView.setFitHeight(160);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        Text text = new Text(label);
        text.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        text.setFill(Color.web("#444"));

        VBox box = new VBox(10, imageView, text);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private VBox createBottomImageCard(String imageUrl, String name) {
        Image image;
        try {
            image = new Image(imageUrl);
        } catch (Exception e) {
            image = new Image("https://via.placeholder.com/100");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        nameText.setFill(Color.web("#333"));

        VBox box = new VBox(8, imageView, nameText);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}
