package com.finalproj.View;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

import com.finalproj.Controller.LawyerProfileController;
import com.finalproj.Controller.UserFormController;
import com.finalproj.Model.Lawyer;
import com.finalproj.Model.User;
import com.google.firebase.database.core.view.Event;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LawyerDashboard {

    private Lawyer lawModel;
    LawyerProfileController lawyerProfileController = new LawyerProfileController();
    Scene lawyer1Scene, lawyer2Scene;
    Stage lawyer1Stage;
    private UserFormController controller = new UserFormController();
    User userModel;
    // String email;

    public LawyerDashboard(Stage lawyer1Stage) {
        this.lawyer1Stage = lawyer1Stage;
        // this.email = email;
    }

    public Scene CreateScene() {
        lawModel = lawyerProfileController.getLawyer("Lawyer","sd@gmail.com");

        // === Top Navigation Bar ===
        Label titleLabel = new Label("Legal Case Management");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18)); // Increased from 16

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backButton = new Button("← Back");
        backButton.setStyle("-fx-background-color: #f0f0f0; -fx-text-fill: #000; -fx-font-weight: bold;");
        backButton.setOnAction(e -> {
            HomePage homePage = new HomePage(lawyer1Stage);
            Scene homeScene = homePage.showHomePage();
            lawyer1Stage.setScene(homeScene);
        });

        HBox navBar = new HBox(20,
                titleLabel,
                // new Label("Theme Library"),
                // new Label("Theme Editor"),
                // new Label("Settings"),
                spacer,
                backButton
        );
        navBar.setPadding(new Insets(15, 25, 15, 25));
        navBar.setStyle("-fx-background-color: #2d3c77; -fx-font-size: 16px;"); // Increased from 14px
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.getChildren().forEach(node -> {
            if (node instanceof Label && node != titleLabel) {
                ((Label) node).setTextFill(Color.LIGHTGRAY);
                ((Label) node).setFont(Font.font("Arial", 14)); // Increased
            }
        });
        titleLabel.setTextFill(Color.WHITE);

        // === Lawyer Profile Card ===
        Circle avatar = new Circle(35);
        avatar.setFill(Color.LIGHTGRAY);
        StackPane avatarPane = new StackPane(avatar);
        avatarPane.setPadding(new Insets(5));

        Label profileName = new Label("sd@gmail.com");
        profileName.setFont(Font.font("Arial", FontWeight.BOLD, 20)); // Increased from 18
        Label profileTitle = new Label(lawModel.getArea_expertise());
        profileTitle.setFont(Font.font("Arial", 14)); // Added font
        Label rating = new Label(lawModel.getExperience());
        rating.setFont(Font.font("Arial", 14)); // Added font
        rating.setTextFill(Color.GRAY);

        ToggleButton statusToggle = new ToggleButton("Available");
        statusToggle.setStyle("-fx-background-color: #e8f5e9;");
        statusToggle.setFont(Font.font("Arial", 14)); // Added font

        VBox profileDetails = new VBox(4, profileName, profileTitle, rating);
        HBox profileTop = new HBox(15, avatarPane, profileDetails);
        profileTop.setAlignment(Pos.CENTER_LEFT);

        HBox statusBox = new HBox(10, new Label("Status:"), statusToggle);
        statusBox.setAlignment(Pos.CENTER_LEFT);

        VBox profileBox = new VBox(10, profileTop, statusBox);
        profileBox.setPadding(new Insets(15));
        profileBox.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dddddd; -fx-border-radius: 6; -fx-background-radius: 6;");
        profileBox.setMaxWidth(1050);
        profileBox.setAlignment(Pos.CENTER_LEFT);

        // === Filter + New Case ===
        //ComboBox<String> filterBox = new ComboBox<>();
        //filterBox.getItems().addAll("All Cases", "Urgent", "New", "In Progress", "Consultation");
        // filterBox.setValue("All Cases");
        // filterBox.setStyle("-fx-font-size: 14px;"); // Increased

        //Button newCaseBtn = new Button("+ New Case");
        // newCaseBtn.setStyle("-fx-background-color: #2d3c77; -fx-text-fill: white; -fx-font-weight: bold;");
        // newCaseBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14)); // Added

        ///HBox filterControls = new HBox(10, filterBox);
        // filterControls.setAlignment(Pos.CENTER_RIGHT);
        // filterControls.setPadding(new Insets(0, 10, 0, 10));

        // === Section Title ===
        Label sectionTitle = new Label("Pending Cases & Queries");
        sectionTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20)); // Increased from 18
        sectionTitle.setPadding(new Insets(10, 0, 0, 0));

        // === Case List Scrollable ===
        VBox caseList = new VBox(15);
        for (User userModel : controller.getAllUserInfo("user")) {
            HBox caseBox = createCase(userModel);
            caseList.getChildren().add(caseBox);
        }
        caseList.setPadding(new Insets(5));

        ScrollPane scrollPane = new ScrollPane(caseList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setMaxHeight(400);

        VBox content = new VBox(20, sectionTitle, scrollPane);
        content.setPadding(new Insets(20));
        content.setMaxWidth(1050);

        // === Main Layout ===
        VBox mainContainer = new VBox(20, navBar, profileBox, content);
        mainContainer.setStyle("-fx-background-color: #f5f7fb;");
        mainContainer.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(mainContainer, 1550, 800);
        lawyer1Stage.setScene(scene);
        lawyer1Stage.show();
        return scene;
    }

    private HBox createCase(User user) {
        Label tagLabel = new Label(user.getChooseCase());
        tagLabel.setStyle("-fx-background-color: #e0e0e0; -fx-padding: 3 7; -fx-background-radius: 4;");
        tagLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13)); // Increased from 11

        Label locationLabel = new Label(user.getLocation());
        locationLabel.setFont(Font.font("Arial", 14)); // Increased from 12

        HBox header = new HBox(10, tagLabel, locationLabel);

        Label titleLabel = new Label(user.getFullName());
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Increased from 14

        Label descLabel = new Label(user.getFullName());
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(650);
        descLabel.setFont(Font.font("Arial", 14)); // Added font

        Label metaLabel = new Label("👤 " + user.getFullName() + "    📅 " + user.getDate() + "    ⏱ " + user.getTime() + " hrs");
        metaLabel.setTextFill(Color.GRAY);
        metaLabel.setFont(Font.font("Arial", 13)); // Increased from 11

        VBox left = new VBox(5, header, titleLabel, descLabel, metaLabel);
        left.setAlignment(Pos.CENTER_LEFT);

        Button reviewBtn = new Button("Review");
        reviewBtn.setStyle("-fx-background-color: #2d3c77; -fx-text-fill: white;");
        reviewBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14)); // Added
        reviewBtn.setOnAction(event -> initializerePage(user));

        VBox right = new VBox(reviewBtn);
        right.setAlignment(Pos.TOP_RIGHT);
        right.setPadding(new Insets(10, 0, 0, 0));

        HBox wrapper = new HBox(20, left, right);
        wrapper.setPadding(new Insets(15));
        wrapper.setAlignment(Pos.TOP_LEFT);
        wrapper.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dddddd; -fx-border-radius: 6; -fx-background-radius: 6;");
        HBox.setHgrow(left, Priority.ALWAYS);

        return wrapper;
    }

    private void initializerePage(User selectedUser) {
        LawyerReview form = new LawyerReview(lawyer1Stage, selectedUser);
        lawyer2Scene = form.createScene();
        lawyer1Stage.setScene(lawyer2Scene);
        lawyer1Stage.show();
    }
}
