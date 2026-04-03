package com.finalproj.View;

import com.finalproj.Controller.NGOFormController;
import com.finalproj.Model.NGO;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

public class NGORegForm {

    Stage ngoStage;
    Scene ngoScene, nScene;

    public NGORegForm(Stage ngoStage) {
        this.ngoStage = ngoStage;
    }

    public Scene createScene() {
        ngoStage.setTitle("NGO Registration");

        // ==== Top Navigation with Back Button ====
        BorderPane topPane = new BorderPane();
        topPane.setPadding(new Insets(12, 20, 12, 20));

        Button backBtn = styledButton("← Back");
        backBtn.setOnAction(e -> {
            HomePage home = new HomePage(ngoStage);
            ngoStage.setScene(home.showHomePage());
        });
        topPane.setRight(backBtn);

        // ==== Info Section ====
        VBox infoBox = new VBox(15);
        infoBox.setPadding(new Insets(20));
        infoBox.setPrefWidth(400);
        infoBox.setStyle("-fx-background-color: #f1f2f6; -fx-background-radius: 10;");

        Label title = styledLabel("📋 NGO Registration Information", 18, "#828996ff");
        Label intro = wrappedLabel("To register your NGO, please provide accurate and complete information including organization details and documentation.");
        Label docTitle = styledLabel("🗂 Documentation Guidelines", 14, "#2d3436");
        Label docList = wrappedLabel("• Clear images of NGO activities\n• Campaign photos showing impact\n• Updated contact info\n• Brief history and mission");
        Label verifTitle = styledLabel("✅ Verification Process", 14, "#2d3436");
        Label verifText = wrappedLabel("Our team will review your registration within 5–7 working days. We may contact you if needed.");

        infoBox.getChildren().addAll(title, intro, docTitle, docList, verifTitle, verifText);

        // ==== Form Section ====
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(20));
        formGrid.setHgap(12);
        formGrid.setVgap(12);

        TextField ngoName = styledField();
        ngoName.setPromptText("Enter NGO Name");

        TextField year = styledField();
        year.setPromptText("Year of Establishment");

        TextField email = styledField();
        email.setPromptText("Email Address");

        TextField helpline = styledField();
        helpline.setPromptText("Helpline Number");

        TextArea address = styledTextArea();
        address.setPromptText("Enter Full Address");

        TextField pinCode = styledField();
        pinCode.setPromptText("Pincode");

        TextArea history = styledTextArea();
        history.setPromptText("Describe your NGO’s history, mission, and impact");
        history.setPrefRowCount(4);


        Button ngoImageBtn = styledButton("Choose NGO Images");
        Label ngoImageLabel = new Label("No files selected");

        Button campaignImageBtn = styledButton("Choose Campaign Images");
        Label campaignImageLabel = new Label("No files selected");

        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.jpeg", "*.png"));

        ngoImageBtn.setOnAction(e -> {
            List<File> files = fileChooser.showOpenMultipleDialog(ngoStage);
            if (files != null && !files.isEmpty()) {
                ngoImageLabel.setText("Selected " + files.size() + " file(s)");
            }
        });

        campaignImageBtn.setOnAction(e -> {
            List<File> files = fileChooser.showOpenMultipleDialog(ngoStage);
            if (files != null && !files.isEmpty()) {
                campaignImageLabel.setText("Selected " + files.size() + " file(s)");
            }
        });

        CheckBox terms = new CheckBox("I agree to the Terms and Conditions");
        Hyperlink termsLink = new Hyperlink("View Terms");

        Button registerBtn = styledButton("Register NGO");
        registerBtn.setMaxWidth(Double.MAX_VALUE);
        registerBtn.setOnAction(e -> {
            NGO nn = fun(0, ngoName.getText(), year.getText(), email.getText(), helpline.getText(), address.getText(), pinCode.getText(), history.getText());
            try {
                Class.forName("com.finalproj.Configuration.FirebaseInitialization");
            } catch (ClassNotFoundException e1) {
                e1.printStackTrace();
            }
            NGOFormController form = new NGOFormController();
            form.addNGO(nn);

            // ✅ Redirect to NGOLogin instead of NGODashboard
            NGOLogin login = new NGOLogin(ngoStage);
            login.createScene();
        });

        formGrid.add(new Label("NGO Name *"), 0, 0);
        formGrid.add(ngoName, 0, 1);

        formGrid.add(new Label("Year of Establishment *"), 1, 0);
        formGrid.add(year, 1, 1);

        formGrid.add(new Label("NGO Email *"), 0, 2);
        formGrid.add(email, 0, 3);

        formGrid.add(new Label("Helpline Number *"), 1, 2);
        formGrid.add(helpline, 1, 3);

        formGrid.add(new Label("Address *"), 0, 4, 2, 1);
        formGrid.add(address, 0, 5, 2, 1);

        formGrid.add(new Label("Pin Code *"), 0, 6);
        formGrid.add(pinCode, 0, 7);

        formGrid.add(new Label("History *"), 0, 8, 2, 1);
        formGrid.add(history, 0, 9, 2, 1);

        VBox ngoImageBox = new VBox(5, ngoImageLabel, ngoImageBtn);
        ngoImageBox.setStyle("-fx-border-color: #a4b0be; -fx-border-style: dashed; -fx-border-radius: 10; -fx-padding: 20;");
        formGrid.add(ngoImageBox, 0, 10, 2, 1);

        VBox campaignImageBox = new VBox(5, campaignImageLabel, campaignImageBtn);
        campaignImageBox.setStyle("-fx-border-color: #a4b0be; -fx-border-style: dashed; -fx-border-radius: 10; -fx-padding: 20;");
        formGrid.add(campaignImageBox, 0, 11, 2, 1);

        HBox termsBox = new HBox(5, terms, termsLink);
        formGrid.add(termsBox, 0, 12, 2, 1);
        formGrid.add(registerBtn, 0, 13, 2, 1);

        VBox formContainer = new VBox(formGrid);
        formContainer.setStyle("""
            -fx-background-color: #e8f0ffff;
            -fx-background-radius: 12;
            -fx-padding: 20;
            -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);
        """);

        HBox content = new HBox(infoBox, formContainer);
        content.setSpacing(30);
        content.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background-color: transparent");

        VBox fullLayout = new VBox(topPane, scrollPane);
        Scene scene = new Scene(fullLayout, 1550, 800);
        ngoStage.setScene(scene);
        ngoStage.show();

        return scene;
    }

    private NGO fun(int id, String ngoName, String year, String email, String helpline, String address, String pincode, String history) {
        return new NGO(0, ngoName, email, pincode, address, history, helpline, year);
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // === Reusable styled methods ===
    private Label styledLabel(String text, int size, String color) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: " + size + "px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");
        return label;
    }

    private Label wrappedLabel(String text) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.setStyle("-fx-text-fill: #2f3542;");
        return label;
    }

    private TextField styledField() {
        TextField tf = new TextField();
        tf.setStyle("-fx-background-radius: 8; -fx-border-color: #7eb0eeff; -fx-border-radius: 8;");
        tf.setPrefWidth(250);
        return tf;
    }

    private TextField styledField(String value) {
        TextField tf = styledField();
        tf.setText(value);
        return tf;
    }

    private TextArea styledTextArea() {
        TextArea ta = new TextArea();
        ta.setWrapText(true);
        ta.setStyle("-fx-background-radius: 8; -fx-border-color: #7c91d6ff; -fx-border-radius: 8;");
        return ta;
    }

    private TextArea styledTextArea(String value) {
        TextArea ta = styledTextArea();
        ta.setText(value);
        return ta;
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
            -fx-background-color: linear-gradient(to right, #576CA8, #2F3C7E);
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
