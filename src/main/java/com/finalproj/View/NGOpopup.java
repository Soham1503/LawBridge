package com.finalproj.View;

import com.finalproj.Model.NGO;
import com.finalproj.Controller.NGOFormController;
import com.finalproj.Dao.UserSession;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;

public class NGOpopup {

    private NGOFormController ngoFormController = new NGOFormController();

    public NGOpopup(String ngoId, Stage primaryStage) {
        NGO selectedNGO = null;

        try {
            List<NGO> ngoList = ngoFormController.getAllNgos("NGO");

            for (NGO n : ngoList) {
                if (n.getName().equalsIgnoreCase(ngoId)) {
                    selectedNGO = n;
                    break;
                }
            }

            if (selectedNGO == null) {
                System.out.println("NGO not found with name: " + ngoId);
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        showNGODetails(selectedNGO, primaryStage);
    }

    private void showNGODetails(NGO ngo, Stage primaryStage) {
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: #F4F6FB;");

        // Top bar
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        topBar.setPadding(new Insets(15));

        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #3C4A99; -fx-text-fill: white;"));
        backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white;"));
        backButton.setOnAction(e -> {
            UserDashboard userDashboard = new UserDashboard(primaryStage,UserSession.getUser());
            primaryStage.setScene(userDashboard.creatScene());
        });

        topBar.getChildren().add(backButton);
        rootLayout.setTop(topBar);

        // Left Sidebar (Static Info)
        VBox leftInfo = new VBox(15);
        leftInfo.setPadding(new Insets(20));
        leftInfo.setPrefWidth(300);
        leftInfo.setStyle("-fx-background-color: #2F3C7E;");
        leftInfo.setAlignment(Pos.TOP_CENTER);

        ImageView infoIcon = new ImageView(new Image("https://img.icons8.com/fluency/96/non-profit-organization.png"));
        infoIcon.setFitWidth(60);
        infoIcon.setFitHeight(60);

        Label ngoLabel = new Label("NGO Insights");
        ngoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        ngoLabel.setTextFill(Color.WHITE);

        Label category = createLeftInfo("Category: Legal Aid");
        Label reach = createLeftInfo("Reach: Pan India");
        Label volunteers = createLeftInfo("Volunteers: 450+");
        Label active = createLeftInfo("Active Since: " + ngo.getYear_of());

        leftInfo.getChildren().addAll(infoIcon, ngoLabel, category, reach, volunteers, active);
        rootLayout.setLeft(leftInfo);

        // Main Content Layout inside ScrollPane
        VBox mainContent = new VBox(30);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(30));

        ImageView icon = new ImageView(new Image("https://img.icons8.com/fluency/96/charity.png"));
        icon.setFitWidth(80);
        icon.setFitHeight(80);
        icon.setEffect(new DropShadow(10, Color.LIGHTGRAY));

        Label heading = new Label("NGO Profile");
        heading.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        heading.setTextFill(Color.web("#2F3C7E"));

        VBox detailsContainer = new VBox(25);
        detailsContainer.setAlignment(Pos.TOP_CENTER);

        // Blocks with bold titles
        VBox block1 = createInfoBlock(
                createBoldLabel("Name: "), createValueLabel(ngo.getName()),
                createBoldLabel("Email: "), createValueLabel(ngo.getEmail())
        );

        VBox block2 = createInfoBlock(
                createBoldLabel("Year of Establishment: "), createValueLabel(ngo.getYear_of()),
                createBoldLabel("Phone: "), createValueLabel(ngo.getHelpline_no())
        );

        VBox block3 = createInfoBlock(
                createBoldLabel("Address: "), createValueLabel(ngo.getAdress())
        );

        VBox block4 = createInfoBlock(
                createBoldLabel("History: "), createValueLabel(ngo.getHistory())
        );

        detailsContainer.getChildren().addAll(block1, block2, block3, block4);
        mainContent.getChildren().addAll(icon, heading, detailsContainer);

        // ScrollPane wrapping main content
        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setStyle("-fx-background-color: transparent;");

        rootLayout.setCenter(scrollPane);

        Scene scene = new Scene(rootLayout, 1550, 800);
        primaryStage.setScene(scene);
    }

    private Label createLeftInfo(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        label.setTextFill(Color.WHITE);
        label.setWrapText(true);
        label.setMaxWidth(250);
        return label;
    }

    private VBox createInfoBlock(Label... labels) {
        VBox box = new VBox(12);
        box.setPadding(new Insets(25));
        box.setAlignment(Pos.TOP_LEFT);
        box.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-border-color: #dcdcdc;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 8, 0, 0, 4);"
        );
        box.setMaxWidth(1000);
        box.setMinHeight(140);
        box.getChildren().addAll(labels);
        return box;
    }

    private Label createBoldLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 17));
        label.setTextFill(Color.web("#1F2F5B"));
        return label;
    }

    private Label createValueLabel(String value) {
        Label label = new Label(value);
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
        label.setWrapText(true);
        label.setTextFill(Color.web("#444444"));
        return label;
    }
}
