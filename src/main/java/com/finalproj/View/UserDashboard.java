package com.finalproj.View;

import com.finalproj.Controller.FirebaseAuthController;
import com.finalproj.Controller.LawyerProfileController;
import com.finalproj.Controller.NGOFormController;
import com.finalproj.Controller.UserFormController;
import com.finalproj.Model.Lawyer;
import com.finalproj.Model.NGO;
import com.finalproj.Model.User;
import com.google.firebase.auth.FirebaseAuth;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class UserDashboard {
    private LawyerProfileController profController = new LawyerProfileController();
    private NGOFormController ngoFormController = new NGOFormController();
    Scene userScene, user1Scene;
    Stage userStage;
    UserFormController userFormController = new UserFormController();
    String email;
    User user;
    // User user = userFormController.getSingleUser("user", email);

    public UserDashboard(Stage userStage, User user) {
        this.userStage = userStage;
        this.user = user;
    }

    public Scene creatScene() {
        System.out.println(user);
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(0));

        // Top bar
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(15));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #2F3C7E;");

        Label logo = new Label("\u2696 LawBridge");
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        logo.setTextFill(Color.WHITE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backButton = new Button("\u2190 Back");
        backButton.setStyle("-fx-background-color: #FBEAEB; -fx-text-fill: #2F3C7E; -fx-font-weight: bold;");
        backButton.setOnAction(e -> {
            HomePage home = new HomePage(userStage);
            Scene homeScene = home.showHomePage();
            userStage.setScene(homeScene);
        });

        topBar.getChildren().addAll(logo, spacer, backButton);

        // Left User Info Panel
        VBox userInfoBox = new VBox(15);
        userInfoBox.setAlignment(Pos.TOP_CENTER);
        userInfoBox.setPadding(new Insets(20));
        userInfoBox.setStyle("-fx-background-color: #E9F1F7; -fx-border-color: #dcdcdc; -fx-border-radius: 8px;");
        userInfoBox.setPrefWidth(250);

        ImageView profileIcon = new ImageView(new Image("https://img.icons8.com/ios-filled/100/user-male-circle.png"));
        profileIcon.setFitHeight(80);
        profileIcon.setFitWidth(80);

        Label userName = new Label();
        userName.setFont(Font.font("soham", FontWeight.BOLD, 18));
        Label memberSince = new Label("soham@gmail.com");
        Label filed = new Label("2023");

        //Button viewProfile = new Button("View Full Profile");
        // viewProfile.setPrefWidth(180);
        // viewProfile.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;");
        // viewProfile.setOnMouseEntered(e -> viewProfile.setStyle("-fx-background-color: #3C4A99; -fx-text-fill: white;"));
        // viewProfile.setOnMouseExited(e -> viewProfile.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;"));

        userInfoBox.getChildren().addAll(profileIcon, userName, memberSince, filed);

        // Main scrollable center area
        VBox scrollableCenter = new VBox(20);
        scrollableCenter.setPadding(new Insets(30, 40, 30, 40));
        scrollableCenter.setStyle("-fx-background-color: #FDFEFF;");

        Label greeting = new Label("Welcome back, John!");
        greeting.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        greeting.setTextFill(Color.web("#2F3C7E"));

        Label subGreeting = new Label("What would you like to do today?");
        subGreeting.setTextFill(Color.GRAY);

        HBox actionButtons = new HBox(20);
        Button reportBtn = new Button("\uD83D\uDCDD Create Incident Report");
        reportBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;");
        reportBtn.setPadding(new Insets(10, 20, 10, 20));
        reportBtn.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        reportBtn.setOnMouseEntered(e -> reportBtn.setStyle("-fx-background-color: #3C4A99; -fx-text-fill: white;"));
        reportBtn.setOnMouseExited(e -> reportBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;"));
        reportBtn.setOnAction(e -> initializerPage());
        actionButtons.getChildren().addAll(reportBtn);

        // LAWYER SECTION
        Label selectLawyerLbl = new Label("Select a Lawyer");
        selectLawyerLbl.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox lawyersBox = new HBox(20);
        lawyersBox.setPadding(new Insets(20));
        lawyersBox.setAlignment(Pos.CENTER_LEFT);

        List<Node> lawyerCards = new ArrayList<>();
        for (Lawyer lawModel : profController.getAllLawyers("Lawyer")) {
            Node card = createLawyerCard(lawModel);
            lawyerCards.add(card);
        }
        lawyersBox.getChildren().addAll(lawyerCards);

        ScrollPane lawyerScrollPane = new ScrollPane(lawyersBox);
        lawyerScrollPane.setFitToHeight(true);
        lawyerScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        lawyerScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        lawyerScrollPane.setStyle("-fx-background-color: transparent;");
        lawyerScrollPane.setPrefHeight(320);

        // NGO SECTION
        Label selectNGOLbl = new Label("Explore NGOs");
        selectNGOLbl.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox ngoBox = new HBox(20);
        ngoBox.setPadding(new Insets(20));
        ngoBox.setAlignment(Pos.CENTER_LEFT);

        List<NGO> ngoList = new ArrayList<>();
        try {
            ngoList = ngoFormController.getAllNgos("NGO");
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (NGO ngo : ngoList) {
            Node card = createNGOCard(ngo.getName(), ngo.getHistory());
            ngoBox.getChildren().add(card);
        }

        ScrollPane ngoScrollPane = new ScrollPane(ngoBox);
        ngoScrollPane.setFitToHeight(true);
        ngoScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        ngoScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        ngoScrollPane.setStyle("-fx-background-color: transparent;");
        ngoScrollPane.setPrefHeight(320);

        scrollableCenter.getChildren().addAll(
                greeting, subGreeting, actionButtons,
                selectLawyerLbl, lawyerScrollPane,
                selectNGOLbl, ngoScrollPane
        );

        ScrollPane mainScrollPane = new ScrollPane(scrollableCenter);
        mainScrollPane.setFitToWidth(true);
        mainScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        mainScrollPane.setStyle("-fx-background-color: transparent;");

        root.setTop(topBar);
        root.setLeft(userInfoBox);
        root.setCenter(mainScrollPane);

        Scene scene = new Scene(root, 1550, 800);
        userStage.setScene(scene);
        userStage.setTitle("User Dashboard - LawBridge");
        userStage.show();
        return scene;
    }

    private VBox createLawyerCard(Lawyer lawModel) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(250);
        card.setStyle("-fx-border-color: #dcdcdc; -fx-background-color: #ffffff; " +
                "-fx-border-radius: 6px; -fx-background-radius: 6px; " +
                "-fx-effect: dropshadow(gaussian, lightgray, 4, 0.2, 0, 2);");

        //ImageView icon = new ImageView(new Image("https://img.icons8.com/color/96/lawyer.png"));
        ImageView icon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/2922/2922510.png"));

        icon.setFitWidth(70);
        icon.setFitHeight(70);

        Label nameLbl = new Label(lawModel.getFullname());
        nameLbl.setFont(Font.font("Verdana", FontWeight.BOLD, 15));

        Label typeLbl = new Label(lawModel.getCases());
        typeLbl.setTextFill(Color.DARKGRAY);

        Label stats = new Label("Cases Solved: " + lawModel.getCases());
        Label success = new Label("Area of Expertise: " + lawModel.getArea_expertise() + "%");
        Label exp = new Label("Experience: " + lawModel.getExperience() + " years");

        Button selectBtn = new Button("Select Lawyer");
        selectBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;");
        selectBtn.setPrefWidth(160);
        selectBtn.setOnMouseEntered(e -> selectBtn.setStyle("-fx-background-color: #3C4A99; -fx-text-fill: white;"));
        selectBtn.setOnMouseExited(e -> selectBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;"));
        selectBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent arg0) {
                initializelpopupPage(lawModel);
            }
        });

        card.getChildren().addAll(icon, nameLbl, typeLbl, stats, success, exp, selectBtn);
        return card;
    }

    private VBox createNGOCard(String name, String mission) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(250);
        card.setStyle("-fx-border-color: #dcdcdc; -fx-background-color: #ffffff; " +
                "-fx-border-radius: 6px; -fx-background-radius: 6px; " +
                "-fx-effect: dropshadow(gaussian, lightgray, 4, 0.2, 0, 2);");

        ImageView logo = new ImageView(new Image("https://img.icons8.com/fluency/96/charity.png"));
        logo.setFitWidth(70);
        logo.setFitHeight(70);

        Label nameLbl = new Label(name);
        nameLbl.setFont(Font.font("Verdana", FontWeight.BOLD, 15));

        Label missionLbl = new Label(mission);
        missionLbl.setWrapText(true);
        missionLbl.setTextFill(Color.DARKGRAY);
        missionLbl.setMaxWidth(220);

        Button learnMore = new Button("View NGO");
        learnMore.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;");
        learnMore.setPrefWidth(160);
        learnMore.setOnMouseEntered(e -> learnMore.setStyle("-fx-background-color: #3C4A99; -fx-text-fill: white;"));
        learnMore.setOnMouseExited(e -> learnMore.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;"));
        learnMore.setOnAction(e -> {
            new NGOpopup(name, userStage);
        });

        card.getChildren().addAll(logo, nameLbl, missionLbl, learnMore);
        return card;
    }

    private void initializerPage() {
        UserForm page = new UserForm(userStage);
        user1Scene = page.createScene();
        userStage.setScene(user1Scene);
        userStage.show();
    }

    private void initializelpopupPage(Lawyer lawModel) {
        Lawyerpopup page = new Lawyerpopup(userStage, lawModel);
        user1Scene = page.createScene();
        userStage.setScene(user1Scene);
        userStage.show();
    }
}
