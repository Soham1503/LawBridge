package com.finalproj.View;

import com.finalproj.Controller.FirebaseAuthController;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LawyerLogin {
    Scene homScene;
    Stage primaryStage;
    public static String loginEmail;
    private VBox loginBox;
    private VBox form;
    private Button signInTab;
    private Button signUpTab;
    private boolean isSignUpMode = false;
    private TextField emailField;
    private PasswordField passwordField;
    private TextField fullNameField;
    private TextField mobileField;


    public LawyerLogin(Stage stage){
        this.primaryStage=stage;
    }

    // @Override
    // public void start(Stage stage) {
    //     this.primaryStage = stage;
    //     showLoginPage();
    // }

    public Scene createScene() {
        HBox main = new HBox();
        main.setPrefSize(1550,800);
        main.setStyle("-fx-background-color: #ffffffff;");

        // Left Panel
        VBox leftPanel = new VBox(25);
        leftPanel.setPrefWidth(640);
        leftPanel.setAlignment(Pos.CENTER_LEFT);
        leftPanel.setPadding(new Insets(60, 40, 60, 60));

        Label logo = new Label("\u2696");
        logo.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 60));

        Label brand = new Label("LawBridge");
        brand.setFont(Font.font("Segoe UI", FontWeight.BOLD, 40));
        brand.setTextFill(Color.web("#2f3640"));

        Label tagline = new Label("Professional Legal Services Platform");
        tagline.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 18));
        tagline.setTextFill(Color.GRAY);

        VBox features = new VBox(30);
        features.setPadding(new Insets(40, 0, 0, 0));
        features.setAlignment(Pos.TOP_LEFT);

        features.getChildren().addAll(
                iconText("\uD83D\uDEE0 Legal Documentation", "Comprehensive document management"),
                iconText("\uD83D\uDC65 Client–Lawyer Portal", "Secure communication platform"),
                iconText("\uD83D\uDEE1 Secure & Confidential", "Bank-level security standards"));

        VBox leftContent = new VBox(15, logo, brand, tagline, features);
        leftContent.setAlignment(Pos.TOP_LEFT);
        leftPanel.getChildren().add(leftContent);

        // Right Panel
        VBox rightPanel = new VBox();
        rightPanel.setPrefWidth(640);
        rightPanel.setAlignment(Pos.TOP_RIGHT);
        rightPanel.setPadding(new Insets(60, 100, 60, 60));

        loginBox = new VBox(25);
        loginBox.setAlignment(Pos.TOP_RIGHT);
        loginBox.setPrefWidth(400);
        loginBox.setPadding(new Insets(10, 0, 0, 0));

        HBox tabSwitch = new HBox(10);
        signInTab = createHoverButton("Sign In", "#ffffff", "#e0e0e0", true);
        signUpTab = createHoverButton("Sign Up", "#f4f6f9", "#e0e0e0", false);
        signInTab.setPrefWidth(120);
        signUpTab.setPrefWidth(120);
        tabSwitch.getChildren().addAll(signInTab, signUpTab);
        tabSwitch.setAlignment(Pos.TOP_RIGHT);

        signInTab.setOnAction(e -> {
            isSignUpMode = false;
            updateForm();
        });

        signUpTab.setOnAction(e -> {
            isSignUpMode = true;
            updateForm();
        });

        loginBox.getChildren().add(tabSwitch);
        form = new VBox(18);
        form.setAlignment(Pos.CENTER_LEFT);
        loginBox.getChildren().add(form);

        loginBox.setEffect(new DropShadow(20, Color.rgb(0, 0, 0, 0.1)));
        loginBox.setStyle("-fx-background-color: #d0d1e0ff; -fx-background-radius: 15; -fx-padding: 20;");

        rightPanel.getChildren().add(loginBox);
        main.getChildren().addAll(leftPanel, rightPanel);

        Scene scene = new Scene(main);
        primaryStage.setTitle("LawBook - Login");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.show();

        updateForm();
        return scene;
    }

    private void updateForm() {
        form.getChildren().clear();
        emailField = styledTextField("Email");
        passwordField = styledPasswordField("Password");

        if (isSignUpMode) {
            Label title = new Label("Create Account");
            title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));

            fullNameField = styledTextField("Full Name");
            mobileField = styledTextField("Mobile Number");

            Button signUpButton = createHoverButton("Sign Up", "#0d1321", "#1a2031", true);
            signUpButton.setPrefWidth(400);
            signUpButton.setTextFill(Color.WHITE);
            signUpButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

            signUpButton.setOnAction(e -> {
                String emailVal = emailField.getText();
                loginEmail = emailVal;
                String passVal = passwordField.getText();

                FirebaseAuthController.signup(emailVal, passVal, success -> {
                    if (success) {
                        showAlert(Alert.AlertType.INFORMATION, "Signup Successful", "Account created successfully.");
                        isSignUpMode = false;
                        System.out.println("111");
                        initializeLawyerprofile();
                        System.out.println("112");
                    }
                    // else {
                    //     showAlert(Alert.AlertType.ERROR, "Signup Failed", "Email in use or weak password.");
                    // }
                });
            });

            form.getChildren().addAll(title, fullNameField, emailField, passwordField, mobileField, signUpButton);
        } else {
            Label title = new Label("Welcome Lawyer");
            title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));

            Label info = new Label("Sign in to access your legal dashboard");
            info.setTextFill(Color.GRAY);
            info.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));

            HBox options = new HBox(10);
            //CheckBox rememberMe = new CheckBox("Remember me");
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            //Hyperlink forgotPassword = new Hyperlink("Forgot password?");
            options.getChildren().addAll( spacer);
            options.setAlignment(Pos.CENTER_LEFT);
            options.setPrefWidth(400);

            Button signInButton = createHoverButton("Sign In", "#0d1321", "#1a2031", true);
            signInButton.setPrefWidth(400);
            signInButton.setTextFill(Color.WHITE);
            signInButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

            signInButton.setOnAction((ActionEvent arg0) -> {
                String emailVal = emailField.getText();
                loginEmail = emailVal;
                String passVal = passwordField.getText();

                FirebaseAuthController.login(emailVal, passVal, success -> {
                    System.out.println("Login callback received: " + success);
                    if (success) {
                        showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome back!");
                        System.out.println("1");
                        initializeLawyerDashboard();
                        System.out.println("2");

                    }
                    // else {
                    //     showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid credentials.");
                    // }
                });
            });

            form.getChildren().addAll(title, info, emailField, passwordField, options, signInButton);
        }
    }

    private TextField styledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefWidth(400);
        tf.setStyle(
                "-fx-background-color: #f4f6f9; -fx-background-radius: 8; -fx-padding: 8 15 8 15; -fx-font-size: 13; -fx-border-color: transparent;");
        return tf;
    }

    private PasswordField styledPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setPrefWidth(400);
        pf.setStyle(
                "-fx-background-color: #f4f6f9; -fx-background-radius: 8; -fx-padding: 8 15 8 15; -fx-font-size: 13; -fx-border-color: transparent;");
        return pf;
    }

    private Button createHoverButton(String text, String baseColor, String hoverColor, boolean bordered) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + baseColor + ";" + (bordered ? "-fx-border-color: #dcdcdc;" : "")
                + "-fx-font-weight: bold; -fx-background-radius: 8;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hoverColor + ";"
                + (bordered ? "-fx-border-color: #dcdcdc;" : "") + "-fx-font-weight: bold; -fx-background-radius: 8;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + baseColor + ";"
                + (bordered ? "-fx-border-color: #dcdcdc;" : "") + "-fx-font-weight: bold; -fx-background-radius: 8;"));
        return btn;
    }

    private VBox iconText(String title, String subtitle) {
        VBox box = new VBox(5);
        box.setAlignment(Pos.TOP_LEFT);
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.web("#2f3640"));
        Label subLabel = new Label(subtitle);
        subLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 12));
        subLabel.setTextFill(Color.GRAY);
        box.getChildren().addAll(titleLabel, subLabel);
        return box;
    }

    private void initializeLawyerDashboard() {
        System.out.println("3");
        //LawyerProfileForm sstage = new LawyerProfileForm(primaryStage);
        LawyerDashboard sstage = new LawyerDashboard(primaryStage);
        primaryStage.setScene( sstage.CreateScene());
    }
    private void  initializeLawyerprofile() {
                        // System.out.println("113");

        LawyerProfileForm sstage = new LawyerProfileForm(primaryStage);
        //LawyerDashboard sstage = new LawyerDashboard(primaryStage);
        primaryStage.setScene( sstage.createScene());
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
