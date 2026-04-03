package com.finalproj.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Query {
    Scene qScene;
    Stage qStage;

    public Query(Stage qStage) {
        this.qStage = qStage;
    }

    public Scene CreateScene() {
        qStage.setTitle("Ask Your Question Anonymously");

        // === Back Button on Top-Right ===
        BorderPane topPane = new BorderPane();
        topPane.setPadding(new Insets(10, 20, 10, 20));

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        backBtn.setOnAction(e -> {
            HomePage home = new HomePage(qStage);
            qStage.setScene(home.showHomePage());
        });

        topPane.setRight(backBtn);

        // === Main Layout ===
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(20));

        Label header = new Label("Ask Your Question Anonymously");
        header.setFont(new Font("Arial", 24));

        Label subheader = new Label("Have a question about design, our tools, or need help? Submit your query anonymously and get expert answers from our community.");

        // === Form Section ===
        VBox formBox = new VBox(10);
        formBox.setPadding(new Insets(10));
        formBox.setStyle("-fx-background-color: #f4f4f4; -fx-border-color: #ddd; -fx-border-radius: 5;");

        Label formTitle = new Label("Submit Your Question");

        TextArea questionInput = new TextArea();
        questionInput.setPromptText("Type your question here... Be as detailed as you'd like. Our community is here to help!");
        questionInput.setWrapText(true);
        questionInput.setPrefRowCount(4);

        Label privacyLabel = new Label("✔ Privacy Protection\nYour question will be posted without any identifying information.");

        HBox buttons = new HBox(10);
        Button submitBtn = new Button("Submit Question");
        Button clearBtn = new Button("Clear Form");

        // === Clear button functionality ===
        clearBtn.setOnAction(e -> questionInput.clear());

        buttons.getChildren().addAll(submitBtn, clearBtn);

        formBox.getChildren().addAll(formTitle, questionInput, privacyLabel, buttons);

        // === Guidelines Section ===
        HBox guidelines = new HBox(30);
        guidelines.setPadding(new Insets(10));
        guidelines.setStyle("-fx-background-color: #eef;");
        guidelines.getChildren().addAll(
                createGuideline("♥ Be Respectful", "Ask questions in a respectful manner."),
                createGuideline("🔍 Be Specific", "Provide context and details."),
                createGuideline("📌 Stay On Topic", "Focus on design-related questions.")
        );

        // === Recent Questions ===
        VBox questionsContent = new VBox(10);
        questionsContent.setPadding(new Insets(10));
        questionsContent.getChildren().addAll(
                createQuestionItem("How do I create subtle gradients that work well with minimalist designs?", "2 hours ago"),
                createQuestionItem("What are the best practices for choosing typography in minimalist design?", "5 hours ago"),
                createQuestionItem("Can someone explain the difference between various design palette tools?", "1 day ago")
        );

        ScrollPane scrollPane = new ScrollPane(questionsContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(200);
        scrollPane.setStyle("-fx-background-color: transparent;");

        VBox questionsSection = new VBox(10);
        Label recentLabel = new Label("Recent Anonymous Questions");
        questionsSection.getChildren().addAll(recentLabel, scrollPane);

        // === Combine All Layouts ===
        mainLayout.getChildren().addAll(header, subheader, formBox, guidelines, questionsSection);
        VBox fullLayout = new VBox(topPane, mainLayout);

        Scene scene = new Scene(fullLayout, 1100, 750);
        qStage.setScene(scene);
        qStage.show();

        return scene;
    }

    private VBox createGuideline(String title, String desc) {
        VBox box = new VBox(5);
        Label titleLbl = new Label(title);
        Label descLbl = new Label(desc);
        box.getChildren().addAll(titleLbl, descLbl);
        return box;
    }

    private VBox createQuestionItem(String question, String time) {
        VBox box = new VBox(3);
        Label timeLbl = new Label(time);
        Label questionLbl = new Label(question);
        questionLbl.setStyle("-fx-font-weight: bold;");
        Label answers = new Label("3 answers");
        answers.setStyle("-fx-font-size: 10px; -fx-text-fill: gray;");
        box.getChildren().addAll(timeLbl, questionLbl, answers);
        box.setStyle("-fx-padding: 10; -fx-border-color: #ccc; -fx-border-width: 1; -fx-background-color: #fff;");
        return box;
    }
}
