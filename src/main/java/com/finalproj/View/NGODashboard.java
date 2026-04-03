package com.finalproj.View;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;


import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class NGODashboard {

    Scene nScene;
    Stage nStage;
    private List<Image> imageList = new ArrayList<>();
    private ImageView imageView = new ImageView();
    private int imageIndex = 0;

    public NGODashboard(Stage nStage) {
        this.nStage = nStage;
    }

    public Scene createScene() {
        nStage.setTitle("NGO Legal Portal");

        // ==== Top Navigation with Back Button ====
        HBox topNav = new HBox();
        topNav.setPadding(new Insets(15, 25, 15, 25));
        topNav.setSpacing(20);
        topNav.setStyle("-fx-background-color: linear-gradient(to right, #2F3C7E, #7b7fecff);");

        Label title = styledLabel("⚖ NGO Legal Portal", 20, "#ffffff");
        HBox.setHgrow(title, Priority.ALWAYS);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: #2f3542; -fx-text-fill: white; -fx-background-radius: 18; -fx-padding: 6 16;");
        backBtn.setOnAction(e -> {
            // NGORegForm regForm = new NGORegForm(nStage);
            HomePage page = new HomePage(nStage);
            nStage.setScene(page.showHomePage());
        });

        topNav.getChildren().addAll(title, spacer, backBtn);

        // ==== Header Section ====
        Label header = styledLabel("Welcome to Your NGO Dashboard", 24, "#2f3542");
        Label subHeader = styledLabel("Manage your legal profile and compliance easily.", 14, "#57606f");

        VBox headerSection = new VBox(6, header, subHeader);
        headerSection.setAlignment(Pos.CENTER);
        headerSection.setPadding(new Insets(25, 15, 25, 15));
        headerSection.setStyle("-fx-background-color: #f1f2f6;");

        // ==== Left - NGO Info ====
        Label profileHeader = styledLabel("📄 NGO Profile", 16, "#1e272e");

        TextField nameField = styledTextField("Nirbhaya");
        TextField emailField = styledTextField("nir@gmail.com");
        TextField regField = styledTextField("1994");
        TextArea descArea = new TextArea("This is a vey old ngo .");
        descArea.setWrapText(true);
        descArea.setPrefRowCount(4);
        descArea.setStyle("-fx-background-radius: 10; -fx-border-color: #ff9a9e; -fx-border-radius: 10;");

        VBox profileBox = new VBox(10,
                profileHeader,
                new Label("NGO Name:"), nameField,
                new Label("Email:"), emailField,
                new Label("Year of Establishment:"), regField,
                new Label("History:"), descArea);
        profileBox.setPadding(new Insets(15));
        profileBox.setPrefWidth(400);
        profileBox.setStyle("-fx-background-color: #ffffff; -fx-border-color: #2f80ed; -fx-border-radius: 12; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, #ccc, 5, 0, 3, 3);");

        // ==== Right - Image section ====
        Label imageSectionHeader = styledLabel("🖼 Showcase Your Work", 16, "#1e272e");

        Button uploadButton = styledButton("Upload Images");
        imageView.setFitWidth(300);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        HBox imageBox = new HBox(imageView);
        imageBox.setAlignment(Pos.CENTER);
        imageBox.setPadding(new Insets(15));
        imageBox.setStyle("-fx-background-color: #f0faff; -fx-border-radius: 10; -fx-background-radius: 10;");

        uploadButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select NGO Images");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", ".jpg", ".jpeg", "*.png"));
            List<File> selectedFiles = fileChooser.showOpenMultipleDialog(nStage);
            if (selectedFiles != null) {
                imageList.clear();
                for (File file : selectedFiles) {
                    imageList.add(new Image(file.toURI().toString()));
                }
                if (!imageList.isEmpty()) {
                    imageView.setImage(imageList.get(0));
                }
            }
        });

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), event -> {
            if (!imageList.isEmpty()) {
                imageIndex = (imageIndex + 1) % imageList.size();
                imageView.setImage(imageList.get(imageIndex));
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        VBox rightColumn = new VBox(15, imageSectionHeader, uploadButton, imageBox);
        rightColumn.setPadding(new Insets(15));
        rightColumn.setPrefWidth(350);
        rightColumn.setStyle("-fx-background-color: #ffffff; -fx-border-color: #10ac84; -fx-border-radius: 12; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, #ccc, 5, 0, 3, 3);");

        // ==== Main Content ====
        HBox mainContent = new HBox(30, profileBox, rightColumn);
        mainContent.setPadding(new Insets(25));
        mainContent.setStyle("-fx-background-color: #fdfefe;");

        // ==== Bottom Section ====
        Label keyAreaTitle = styledLabel("📌 NGO Legal Focus Areas", 16, "#2d3436");
        Label keyAreaDesc = styledLabel("Understand critical legal requirements for smooth operation", 13, "#636e72");

        VBox keyAreaHeader = new VBox(5, keyAreaTitle, keyAreaDesc);
        keyAreaHeader.setAlignment(Pos.CENTER);
        HBox keyCards = new HBox(20,
                createBottomCard("Legal Aid", "Help with NGO registration, compliance & guidance.", "https://nalsa.gov.in/legal-aid/"),
                createBottomCard("Tax Liabilities", "Exemptions, 12A, and 80G certification.", "https://cleartax.in/s/charitable-trusts-ngo-income-tax-benefits"),
                createBottomCard("Governance", "Best practices for board structure and strategy.", "https://ngo.management/introduction-to-ngo-management/governance-in-ngo-success/"));
        keyCards.setAlignment(Pos.CENTER);
        keyCards.setPadding(new Insets(5));

        VBox bottomSection = new VBox(10, keyAreaHeader, keyCards);
        bottomSection.setPadding(new Insets(5));
        bottomSection.setStyle("-fx-background-color: #ecf0f1;");

        // ==== Root Layout ====
        VBox root = new VBox(topNav, headerSection, mainContent, bottomSection);
        root.setStyle("-fx-background-color: #ffffff;");
        Scene scene = new Scene(root, 1550, 800);
        nStage.setScene(scene);
        nStage.show();
        return scene;
    }

    // ==== UI Helper Methods ====
    private VBox createBottomCard(String title, String desc, String url) {
        Label t = styledLabel(title, 14, "#2d3436");
        Label d = new Label(desc);
        d.setWrapText(true);
        d.setStyle("-fx-text-fill: #636e72;");

        Button learnMore = new Button("Learn More");
        learnMore.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-background-radius: 10;");
        learnMore.setOnMouseEntered(e -> learnMore.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-background-radius: 10;"));
        learnMore.setOnMouseExited(e -> learnMore.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-background-radius: 10;"));

        learnMore.setOnAction(e -> {
            try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox box = new VBox(10, t, d, learnMore);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-border-color: #dfe6e9; -fx-background-color: #ffffff; -fx-border-radius: 12; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, #ccc, 4, 0, 3, 3);");
        box.setPrefWidth(250);
        return box;
    }

    private Label styledLabel(String text, int size, String colorHex) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, size));
        label.setTextFill(Color.web(colorHex));
        return label;
    }

    private TextField styledTextField(String value) {
        TextField tf = new TextField(value);
        tf.setStyle("-fx-background-radius: 10; -fx-border-color: #ced6e0; -fx-border-radius: 10;");
        tf.setPrefWidth(300);
        return tf;
    }

    private Button styledButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("""
            -fx-background-color: linear-gradient(to right, #2F3C7E, #2F3C7E);
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-background-radius: 20;
            -fx-padding: 8 16;
        """);
        btn.setOnMouseEntered(e -> btn.setStyle("""
            -fx-background-color: linear-gradient(to right, #2F3C7E, #2F3C7E);
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-background-radius: 20;
            -fx-padding: 8 16;
        """));
        btn.setOnMouseExited(e -> btn.setStyle("""
            -fx-background-color: linear-gradient(to right, #2F3C7E, #2F3C7E);
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-background-radius: 20;
            -fx-padding: 8 16;
        """));
        return btn;
    }
}