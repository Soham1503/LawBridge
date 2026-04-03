package com.finalproj.View;
import com.finalproj.Controller.UserFormController;
import com.finalproj.Dao.UserSession;

import javafx.scene.Scene;
import javafx.stage.Stage;

import com.finalproj.Model.User;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;

public class UserForm {
    Scene user1Scene;
    Stage user1Stage;
    
    public UserForm(){

    }

    public UserForm(Stage user1Stage){
        this.user1Stage = user1Stage;
    }

    public Scene createScene(){
        VBox form = new VBox(20);
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: linear-gradient(to bottom right, #9d9fb1ff, #EBEDEE);");

        VBox contentContainer = new VBox(25);
        contentContainer.setPadding(new Insets(40));
        contentContainer.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 12, 0, 0, 3);"
        );

        // --- Top bar with Back Button ---
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        Button backBtn = createButton("🔙 Back", "#2F3C7E");
        backBtn.setOnAction(e -> {
            UserDashboard dashboard = new UserDashboard(user1Stage,UserSession.getUser());
            user1Scene = dashboard.creatScene();
        });
        topBar.getChildren().add(backBtn);

        // Title
        HBox titleBox = new HBox(15);
        titleBox.setAlignment(Pos.CENTER);
        Label icon = new Label("📝");
        icon.setFont(Font.font(30));
        Label formTitle = new Label("Incident Report Form");
        formTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        formTitle.setTextFill(Color.web("#333"));

        titleBox.getChildren().addAll(icon, formTitle);

        Label subtitle = new Label("Please provide detailed information about the incident.");
        subtitle.setFont(Font.font("Segoe UI", 14));
        subtitle.setTextFill(Color.web("#666"));
        subtitle.setAlignment(Pos.CENTER);

        // Sections
        VBox userInfoSection = createColorfulSection("👤 User Information", "#E0E8F9");
        TextField nameField = createTextField("Full Name", 300);
        TextField emailField = createTextField("Email", 300);
        HBox userRow = new HBox(15, nameField, emailField);
        userInfoSection.getChildren().add(userRow);

        VBox contactSection = createColorfulSection("📞 Contact Information", "#E0E8F9");
        TextField phoneField = createTextField("Phone", 300);
        TextField addressField = createTextField("Address", 300);
        HBox contactRow = new HBox(15, phoneField, addressField);
        contactSection.getChildren().add(contactRow);

        VBox caseSection = createColorfulSection("⚖ Case Type", "#E0E8F9");
        ComboBox<String> caseBox = createComboBox();
        caseBox.getItems().addAll("Theft", "Assault", "Fraud", "Murder", "Cyber Crime", "Others...");
        caseBox.setPrefWidth(620);
        caseSection.getChildren().add(caseBox);

        VBox incidentSection = createColorfulSection("📍 Incident Details", "#E0E8F9");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Select Date");
        datePicker.setPrefWidth(300);
        TextField timeField = createTextField("Time (e.g. 03:30 PM)", 300);
        HBox dateTime = new HBox(15, datePicker, timeField);

        TextField locationField = createTextField("Incident Location", 620);
        TextArea descriptionField = createTextArea("Describe what happened...", 4);
        TextArea suspectField = createTextArea("Any suspects known?", 3);
        TextArea evidenceField = createTextArea("Evidence or property involved?", 3);

        incidentSection.getChildren().addAll(
            createLabel("🗓 Date & Time"), dateTime,
            createLabel("📌 Location"), locationField,
            createLabel("📖 Description"), descriptionField,
            createLabel("🕵 Suspect Info"), suspectField,
            createLabel("📂 Evidence"), evidenceField
        );

        // Buttons
        HBox buttons = new HBox(20);
        buttons.setAlignment(Pos.CENTER);

        Button submitBtn = createButton("✅ Submit", "#4CAF50");
        //Button saveBtn = createButton("💾 Save Draft", "#2196F3");
        //Button resetBtn = createButton("🔄 Reset", "#f44336");

        submitBtn.setOnAction(e -> {
            UserDashboard dashboard = new UserDashboard(user1Stage,UserSession.getUser());
            user1Scene = dashboard.creatScene();
            try {
                Class.forName("com.finalproj.Configuration.FirebaseInitialization");
            } catch (ClassNotFoundException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
        }
        User user = new User(nameField.getText(), emailField.getText(),phoneField.getText() ,addressField.getText(),caseBox.getValue(),datePicker.getPromptText(),timeField.getText(),locationField.getText(),descriptionField.getText(),suspectField.getText(),evidenceField.getText());
        UserFormController userForm = new UserFormController();
        System.out.println("submit UserModel : "+user);
        userForm.addUser(user);
        });

        buttons.getChildren().addAll(submitBtn);

        contentContainer.getChildren().addAll(topBar, titleBox, subtitle,
            userInfoSection, contactSection, caseSection, incidentSection, buttons);

        form.getChildren().add(contentContainer);

        ScrollPane scroll = new ScrollPane(form);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent;");
        scroll.setPadding(new Insets(20));

        Scene scene = new Scene(scroll, 1550, 800);
        user1Stage.setScene(scene);
        user1Stage.show();
        return scene;
    }

    

    // private User fun (String fullname , String email,String phone, String address , String caseBox,String date, String time, String location ,String discription ,String suspectinfo,String evidence){
    //     return new User( fullname, email, phone, address, caseBox, date, time, location, discription, suspectinfo, evidence);
    // }

    // ---------------- Utility Methods ------------------

    private VBox createColorfulSection(String title, String bgColor) {
        VBox section = new VBox(10);
        section.setPadding(new Insets(20));
        section.setStyle(
            "-fx-background-color: " + bgColor + "; " +
            "-fx-background-radius: 10; -fx-border-radius: 10; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 6, 0, 0, 1);"
        );
        Label lbl = new Label(title);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        lbl.setTextFill(Color.web("#222"));
        section.getChildren().add(lbl);
        return section;
    }

    private Label createLabel(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 13));
        lbl.setTextFill(Color.web("#444"));
        return lbl;
    }

    private TextField createTextField(String prompt, int width) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefWidth(width);
        tf.setStyle("-fx-background-color: #fff; -fx-border-color: #ccc; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;");

        tf.setOnMouseEntered(e -> tf.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #999; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;"));
        tf.setOnMouseExited(e -> tf.setStyle("-fx-background-color: #fff; -fx-border-color: #ccc; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;"));

        return tf;
    }

    private TextArea createTextArea(String prompt, int rows) {
        TextArea ta = new TextArea();
        ta.setPromptText(prompt);
        ta.setPrefRowCount(rows);
        ta.setWrapText(true);
        ta.setPrefWidth(620);
        ta.setStyle("-fx-background-color: #fff; -fx-border-color: #ccc; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;");
        return ta;
    }

    private ComboBox<String> createComboBox() {
        ComboBox<String> cb = new ComboBox<>();
        cb.setPromptText("Choose a case type...");
        cb.setStyle("-fx-background-color: #fff; -fx-border-color: #ccc; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8;");
        return cb;
    }

    private Button createButton(String text, String color) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-background-radius: 20; -fx-padding: 10 20 10 20; -fx-cursor: hand;"
        );

        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: derive(" + color + ", 20%); " +
            "-fx-background-radius: 20; -fx-padding: 10 20 10 20; -fx-cursor: hand;"
        ));

        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-background-radius: 20; -fx-padding: 10 20 10 20; -fx-cursor: hand;"
        ));

        return btn;
    }
}
