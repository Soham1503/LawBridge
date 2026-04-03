package com.finalproj.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.Cursor;
import java.awt.Desktop;
import java.net.URI;

public class GovPortal {

    Stage gStage;
    Scene gScene;

    public GovPortal(Stage gStage) {
        this.gStage = gStage;
    }

    public Scene createScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #d5d7daff;");

        // Top bar
        Button backBtn = new Button("⟵ Back");
        backBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 20;");
        backBtn.setOnAction(e -> {
            HomePage home = new HomePage(gStage);
            Scene homeScene = home.showHomePage();
            gStage.setScene(homeScene);
        });

        Label topTitle = new Label("Government Helpline Services");
        topTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        topTitle.setTextFill(Color.web("#2F3C7E"));

        HBox topBar = new HBox();
        topBar.setPadding(new Insets(10, 0, 20, 0));
        topBar.setSpacing(10);
        topBar.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topBar.getChildren().addAll(topTitle, spacer, backBtn);

        // Left VBox
        VBox leftContent = new VBox(15);
        leftContent.setPadding(new Insets(10));
        leftContent.setStyle("-fx-background-color: #123c6fff; -fx-background-radius: 12;");

        Label infoTitle = new Label("How Government Helps");
        infoTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        infoTitle.setTextFill(Color.BLACK);

        VBox helpSections = new VBox(10);
        helpSections.setPadding(new Insets(10));
        helpSections.getChildren().addAll(
            createHelpItem("Healthcare Services", "Access to free medical care, vaccination programs, and health insurance schemes."),
            createHelpItem("Education Support", "Free primary education, scholarships, and skill development initiatives."),
            createHelpItem("Employment Assistance", "Job placement, unemployment benefits, vocational training."),
            createHelpItem("Housing Programs", "Affordable housing through subsidies for low-income families."),
            createHelpItem("Disaster Relief", "Support for victims of floods, earthquakes, and other calamities."),
            createHelpItem("Digital India Services", "Free Wi-Fi zones, digital education, and e-Government portals."),
            createHelpItem("Public Transport Benefits", "Free/subsidized travel for students, seniors, and the disabled."),
            createHelpItem("Agricultural Support", "Crop insurance, subsidies, and tools for farmers."),
            createHelpItem("Legal Aid Services", "Free legal consultations and legal awareness drives."),
            createHelpItem("Environmental Schemes", "Grants for eco-projects, solar subsidies, tree planting.")
        );

        ScrollPane helpScroll = new ScrollPane(helpSections);
        helpScroll.setFitToWidth(true);
        helpScroll.setPrefHeight(500);
        helpScroll.setStyle("-fx-background-color: transparent;");

        leftContent.getChildren().addAll(infoTitle, helpScroll);
        VBox.setVgrow(helpScroll, Priority.ALWAYS);
        leftContent.setPrefWidth(420);

        // Center VBox
        VBox centerBox = new VBox(15);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(10));
        centerBox.setStyle("-fx-background-color: #123c6fff; -fx-background-radius: 12;");

        Label centerTitle = new Label("🏛️ Government Schemes");
        centerTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        centerTitle.setTextFill(Color.BLACK);

        Label centerDesc = new Label("Explore all available government schemes and benefits");
        centerDesc.setFont(Font.font("Arial", 14));
        centerDesc.setTextFill(Color.web("#193877ff"));

        Button viewSchemes = new Button("→ View Schemes");
        viewSchemes.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-size: 13px; -fx-background-radius: 18;");
        viewSchemes.setCursor(Cursor.HAND);
        viewSchemes.setOnAction(e -> openSchemeInfo());

        VBox centerWrapper = new VBox(centerTitle, centerDesc, viewSchemes);
        centerWrapper.setAlignment(Pos.CENTER);
        centerWrapper.setSpacing(10);
        centerWrapper.setPadding(new Insets(10));

        ScrollPane centerScroll = new ScrollPane(centerWrapper);
        centerScroll.setFitToWidth(true);
        centerScroll.setStyle("-fx-background-color: transparent;");
        centerScroll.setPrefHeight(500);

        centerBox.getChildren().add(centerScroll);
        centerBox.setPrefWidth(420);

        // Right VBox
        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        rightBox.setStyle("-fx-background-color: #123c6fff; -fx-background-radius: 12;");

        Label rightTitle = new Label("📞 Government Helplines");
        rightTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        rightTitle.setTextFill(Color.BLACK);

        VBox helplines = new VBox(8);
        helplines.getChildren().addAll(
            createHelpline("Emergency Services", "Police, Fire, Medical", "112"),
            createHelpline("Citizen Helpline", "General queries & complaints", "1100"),
            createHelpline("Health Ministry", "Health related assistance", "1075"),
            createHelpline("Women Helpline", "Women safety & support", "1091"),
            createHelpline("Child Helpline", "Child protection services", "1098"),
            createHelpline("Senior Citizens", "Elder care helpline", "14567")
        );

        Label note = new Label("All helplines are available 24/7");
        note.setFont(Font.font("Arial", FontPosture.ITALIC, 12));
        note.setTextFill(Color.BLACK);

        VBox rightWrapper = new VBox(rightTitle, helplines, note);
        rightWrapper.setSpacing(10);
        rightWrapper.setPadding(new Insets(10));

        ScrollPane rightScroll = new ScrollPane(rightWrapper);
        rightScroll.setFitToWidth(true);
        rightScroll.setPrefHeight(500);
        rightScroll.setStyle("-fx-background-color: transparent;");

        rightBox.getChildren().add(rightScroll);
        rightBox.setPrefWidth(420);

        // Grid Layout
        GridPane grid = new GridPane();
        grid.setHgap(30);
        grid.setPadding(new Insets(10));
        grid.add(leftContent, 0, 0);
        grid.add(centerBox, 1, 0);
        grid.add(rightBox, 2, 0);

        // Centered Wrapper for GridPane
        HBox gridWrapper = new HBox(grid);
        gridWrapper.setAlignment(Pos.CENTER);

        root.setTop(topBar);
        root.setCenter(gridWrapper);

        gScene = new Scene(root, 1550, 800);
        return gScene;
    }

    private VBox createHelpItem(String title, String desc) {
        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLbl.setTextFill(Color.BLACK);

        Label descLbl = new Label(desc);
        descLbl.setWrapText(true);
        descLbl.setTextFill(Color.web("#fdfdfd"));

        VBox box = new VBox(4, titleLbl, descLbl);
        box.setStyle("-fx-padding: 8 0 8 0; -fx-border-color: white; -fx-border-width: 0 0 1 0;");
        return box;
    }

    private VBox createHelpline(String title, String subtitle, String number) {
        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLbl.setTextFill(Color.web("#2F3C7E"));

        Label subtitleLbl = new Label(subtitle);
        subtitleLbl.setFont(Font.font("Arial", 12));
        subtitleLbl.setTextFill(Color.web("#2F3C7E"));

        Label numberLbl = new Label(number);
        numberLbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        numberLbl.setTextFill(Color.web("#2F3C7E"));

        VBox box = new VBox(2, titleLbl, subtitleLbl, numberLbl);
        box.setPadding(new Insets(8));
        box.setStyle("-fx-background-color: #f1f6fd; -fx-background-radius: 8;");
        return box;
    }

    private void openSchemeInfo() {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Why Government Schemes are Important");

        Label heading = new Label("Why Government Schemes are Important");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        heading.setTextFill(Color.web("#2F3C7E"));

        Label info = new Label("Government schemes provide social security, financial aid,\nand ensure inclusive development for all citizens.");
        info.setFont(Font.font("Arial", 14));
        info.setWrapText(true);

        Hyperlink link = new Hyperlink("Explore all schemes on socialjustice.gov.in");
        link.setFont(Font.font("Arial", FontPosture.REGULAR, 14));
        link.setOnAction(e -> {
            try {
                Desktop.getDesktop().browse(new URI("https://socialjustice.gov.in/scheme-cat"));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox content = new VBox(15, heading, info, link);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);

        Scene popupScene = new Scene(content, 400, 220);
        popup.setScene(popupScene);
        popup.showAndWait();
    }
}
