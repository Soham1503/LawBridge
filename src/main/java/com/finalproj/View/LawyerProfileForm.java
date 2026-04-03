package com.finalproj.View;

import com.finalproj.Controller.LawyerProfileController;
import com.finalproj.Model.Lawyer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.*;

public class LawyerProfileForm {

    Stage stage;
    ImageView profileImageView = new ImageView();

    // TextFields
    TextField fullNameField = new TextField();
    TextField emailField = new TextField();
    TextField phoneField = new TextField();
    TextField addressField = new TextField();
    TextField pincodeField = new TextField();

    TextField llbScoreField = new TextField();
    TextField barExamScoreField = new TextField();

    TextField experienceField = new TextField();
    TextField casesHandledField = new TextField();

    TextField expertiseField = new TextField();

    public LawyerProfileForm(Stage stage) {
        this.stage = stage;
    }

    public Scene createScene() {
        VBox outer = new VBox();
        outer.setStyle("-fx-background-color: linear-gradient(to bottom right, #9d9fb1ff, #EBEDEE);");
        outer.setPadding(new Insets(30));

        VBox container = new VBox(25);
        container.setPadding(new Insets(40));
        container.setAlignment(Pos.TOP_CENTER);
        container.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 12, 0, 0, 3);"
        );

        // Back Button
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        Button backButton = createButton("← Back", "#2F3C7E");
        backButton.setOnAction(e -> {
            HomePage home = new HomePage(stage);
            stage.setScene(home.showHomePage());
        });
        topBar.getChildren().add(backButton);

        // Profile Photo Upload (at top center)
        VBox profileBox = new VBox(10);
        profileBox.setAlignment(Pos.CENTER);

        profileImageView.setFitWidth(120);
        profileImageView.setFitHeight(120);
        profileImageView.setPreserveRatio(true);
        profileImageView.setStyle("-fx-border-color: #ccc; -fx-border-radius: 60; -fx-background-radius: 60;");

        // Title
        HBox titleBox = new HBox(15);
        titleBox.setAlignment(Pos.CENTER);
        Label icon = new Label("👨‍⚖️");
        icon.setFont(Font.font(30));
        Label title = new Label("Lawyer Profile Form");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#2F3C7E"));
        titleBox.getChildren().addAll(icon, title);

        Label subtitle = new Label("Please provide accurate information about the lawyer.");
        subtitle.setFont(Font.font("Segoe UI", 14));
        subtitle.setTextFill(Color.web("#666"));

        // Personal Info Section
        VBox personalSection = createColorfulSection("👤 Personal Info");
        setTextField(fullNameField, "Full Name", 300);
        setTextField(emailField, "Email", 300);
        setTextField(phoneField, "Phone", 300);
        setTextField(addressField, "Address", 300);
        setTextField(pincodeField, "Pin code", 300);
        HBox personalRow = new HBox(15, fullNameField, emailField, phoneField, addressField, pincodeField);
        personalSection.getChildren().add(personalRow);

        // Qualification Section
        VBox qualificationSection = createColorfulSection("Qualification");
        setTextField(llbScoreField, "LLB Score", 300);
        setTextField(barExamScoreField, "Bar exam Score", 300);
        HBox qualificationRow = new HBox(15, llbScoreField, barExamScoreField);
        qualificationSection.getChildren().add(qualificationRow);

        // Experience Section
        VBox experienceSection = createColorfulSection("Professional Experience");
        setTextField(experienceField, "Years of Experience", 300);
        setTextField(casesHandledField, "No of cases Handled", 300);
        HBox experienceRow = new HBox(15, experienceField, casesHandledField);
        experienceSection.getChildren().add(experienceRow);

        // Expertise Section
        VBox expertiseSection = createColorfulSection("⚖️ Area of Expertise");
        setTextField(expertiseField, "e.g. Family Law, Criminal Law", 620);
        expertiseSection.getChildren().add(expertiseField);

        // Submit Button
        HBox buttons = new HBox(20);
        buttons.setAlignment(Pos.CENTER);
        Button submitBtn = createButton("✅ Submit", "#4CAF50");
        submitBtn.setOnAction(e -> {
            try {
                Class.forName("com.finalproj.Configuration.FirebaseInitialization");
            } catch (ClassNotFoundException e1) {
                e1.printStackTrace();
            }

            Lawyer lawyer = new Lawyer(
                0,
                fullNameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                addressField.getText(),
                pincodeField.getText(),
                llbScoreField.getText(),
                barExamScoreField.getText(),
                expertiseField.getText(),
                casesHandledField.getText(),
                experienceField.getText()
            );

            LawyerProfileController form = new LawyerProfileController();
            form.addLawyerInfo(lawyer);

            // 🔁 Navigate to Subscription page
            Subscription sub = new Subscription(stage);
            stage.setScene(sub.creatScene());
        });

        buttons.getChildren().addAll(submitBtn);

        container.getChildren().addAll(
            topBar, titleBox, profileBox, subtitle,
            personalSection, qualificationSection, expertiseSection, experienceSection,
            buttons
        );

        outer.getChildren().add(container);

        ScrollPane scrollPane = new ScrollPane(outer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPadding(new Insets(20));

        return new Scene(scrollPane, 1550, 800);
    }

    // ---------------- Utility Methods ------------------

    private VBox createColorfulSection(String title) {
        VBox section = new VBox(15);
        section.setPadding(new Insets(20));
        section.setStyle(
            "-fx-background-color: #E0E8F9; " +
            "-fx-background-radius: 10; -fx-border-radius: 10; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 6, 0, 0, 1);"
        );
        Label header = new Label(title);
        header.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        header.setTextFill(Color.web("#222"));
        section.getChildren().add(header);
        return section;
    }

    private void setTextField(TextField tf, String prompt, int width) {
        tf.setPromptText(prompt);
        tf.setPrefWidth(width);
        tf.setStyle(
            "-fx-background-color: #fff; -fx-border-color: #ccc;" +
            "-fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;"
        );
        tf.setOnMouseEntered(e -> tf.setStyle(
            "-fx-background-color: #f5f5f5; -fx-border-color: #999;" +
            "-fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;"
        ));
        tf.setOnMouseExited(e -> tf.setStyle(
            "-fx-background-color: #fff; -fx-border-color: #ccc;" +
            "-fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;"
        ));
    }

    private Button createButton(String text, String color) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-background-radius: 20; -fx-padding: 10 20 10 20; -fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: derive(" + color + ", 20%);" +
            "-fx-background-radius: 20; -fx-padding: 10 20 10 20; -fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-background-radius: 20; -fx-padding: 10 20 10 20; -fx-cursor: hand;"
        ));
        return btn;
    }
}
