package com.finalproj.View;

import com.finalproj.Dao.UserSession;
import com.finalproj.Model.Lawyer;
import com.finalproj.View.PopupUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Lawyerpopup {

    private Lawyer lawModel;
    Stage lawyerpopStage;

    public Lawyerpopup(Stage lawyerpopStage, Lawyer lawModel) {
        this.lawModel = lawModel;
        this.lawyerpopStage = lawyerpopStage;
    }

    public Scene createScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #F5F9FF;");

        // Top Bar
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.TOP_RIGHT);

        Button backButton = new Button("← Back");
        backButton.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20;");
        backButton.setOnAction(e -> {
            UserDashboard dashboard = new UserDashboard(lawyerpopStage,UserSession.getUser());
            Scene dashScene = dashboard.creatScene();
            lawyerpopStage.setScene(dashScene);
        });

        topBar.getChildren().add(backButton);
        root.setTop(topBar);

        // Sidebar
        VBox profileBox = new VBox(12);
        profileBox.setPrefWidth(260);
        profileBox.setPadding(new Insets(20));
        profileBox.setStyle("-fx-background-color: #DCEAFB; -fx-border-color: #e5e7eb; -fx-border-radius: 8;");
        profileBox.setAlignment(Pos.TOP_CENTER);

        ImageView imageView = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/2922/2922510.png"));
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);

        Label name = new Label(lawModel.getFullname());
        name.setFont(Font.font("System", FontWeight.BOLD, 18));

        VBox contactInfo = new VBox(10);
        contactInfo.setPadding(new Insets(10));
        contactInfo.getChildren().addAll(
                styledLabel("📞 " + lawModel.getPhone()),
                styledLabel("📧 " + lawModel.getEmail()),
                styledLabel("📍 " + lawModel.getAddress())
        );

        profileBox.getChildren().addAll(imageView, name, contactInfo);

        // Center Content
        VBox centerContent = new VBox(25);
        centerContent.setPadding(new Insets(0, 0, 0, 40));

        VBox qualificationsBox = createSectionBox("#FFFFFF");
        Label qTitle = sectionTitle("🧾 Qualifications");

        GridPane qGrid = new GridPane();
        qGrid.setHgap(40);
        qGrid.setVgap(12);
        qGrid.setPadding(new Insets(10));

        qGrid.add(standardLabel("LLB Score:"), 0, 0);
        qGrid.add(valueLabel(lawModel.getLlb_()), 1, 0);
        qGrid.add(standardLabel("Bar Exam Score:"), 2, 0);
        qGrid.add(valueLabel(lawModel.getBar_sco()), 3, 0);

        qGrid.add(standardLabel("Certifications:"), 0, 1);
        qGrid.add(valueLabel("• Corporate Law\n• Family Law\n• Mediation"), 1, 1);

        qualificationsBox.getChildren().addAll(qTitle, qGrid);

        VBox experienceBox = createSectionBox("#FFFFFF");
        Label expTitle = sectionTitle("💼 Professional Experience");

        HBox expStats = new HBox(60);
        expStats.setAlignment(Pos.CENTER);
        expStats.setPadding(new Insets(10));

        VBox exp1 = new VBox(valueLabel(lawModel.getExperience()), standardLabel("Years of Experience"));
        VBox exp2 = new VBox(valueLabel(lawModel.getCases()), standardLabel("Cases Handled"));

        exp1.setAlignment(Pos.CENTER);
        exp2.setAlignment(Pos.CENTER);

        expStats.getChildren().addAll(exp1, exp2);
        experienceBox.getChildren().addAll(expTitle, expStats);

        VBox practiceBox = createSectionBox("#FFFFFF");
        Label pTitle = sectionTitle("⚖ Practice Areas");

        FlowPane tagPane = new FlowPane(10, 10);
        tagPane.setPadding(new Insets(10));
        String[] tags = {lawModel.getArea_expertise()};

        for (String tag : tags) {
            Label label = new Label(tag);
            label.setStyle("-fx-background-color: #E5EAF5; -fx-padding: 6 12; -fx-border-radius: 10; -fx-background-radius: 10; -fx-font-size: 14px;");
            tagPane.getChildren().add(label);
        }

        practiceBox.getChildren().addAll(pTitle, tagPane);

        HBox buttons = new HBox(20);
        buttons.setPadding(new Insets(10, 0, 0, 10));
        buttons.setAlignment(Pos.CENTER_LEFT);

        Button scheduleBtn = new Button("Book Now");
        scheduleBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 20;");
        buttons.getChildren().addAll(scheduleBtn);

        centerContent.getChildren().addAll(qualificationsBox, experienceBox, practiceBox, buttons);

        ScrollPane scrollPane = new ScrollPane(centerContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        root.setLeft(profileBox);
        root.setCenter(scrollPane);

        StackPane stackPane = new StackPane(root); // important for layering

        // ⬇️ Use the reusable popup
        scheduleBtn.setOnAction(e -> {
            PopupUtil.showCardPopup(stackPane,
                    "✅ Your meeting will be scheduled soon with the lawyer",
                    () -> System.out.println("Popup closed"));
        });

        Scene scene = new Scene(stackPane, 1550, 800);
        lawyerpopStage.setTitle("Attorney Profile - Exact UI");
        lawyerpopStage.setScene(scene);
        lawyerpopStage.show();

        return scene;
    }

    private VBox createSectionBox(String color) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: " + color + "; -fx-border-color: #E0E0E0; -fx-border-radius: 10; -fx-background-radius: 10;");
        return box;
    }

    private Label sectionTitle(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("System", FontWeight.BOLD, 18));
        return label;
    }

    private Label standardLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("System", FontWeight.NORMAL, 16));
        return label;
    }

    private Label valueLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("System", FontWeight.BOLD, 16));
        return label;
    }

    private Label styledLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("System", FontWeight.NORMAL, 14));
        return label;
    }
}
