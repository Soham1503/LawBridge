package com.finalproj.View;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;

public class HomePage {

    Scene homeScene, LawyerScene, ngoScene, gScene, userScene, sosScene, qScene,AUScene;
    Stage homeStage;

    public HomePage(Stage homeStage) {
        this.homeStage = homeStage;
    }

    // public void start(Stage stage) throws Exception {
    //         this.homeStage=stage;
    //         showHomePage();
    // }

    public Scene showHomePage() {
        homeStage.setTitle("LawBridge - Legal Portal");

        // -------- TOP BAR --------
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e0e0e0;");

        Label logo = new Label("⚖ LawBridge");
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        logo.setTextFill(Color.web("#2F3C7E"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button userBtn = styledNavButton("User", "#2F3C7E");
        Button lawyerBtn = styledNavButton("Lawyer", "#2F3C7E");
        Button ngoBtn = styledNavButton("NGO", "#2F3C7E");
        Button govBtn = styledNavButton("Government Authorities", "#2F3C7E");
        Button AboutUsBtn = styledNavButton("ABout US", "#2F3C7E");
        Button sosBtn = styledNavButton("SOS", "#cb0805ff");

        

        userBtn.setOnAction(e -> initializeUserLoginpage());
        lawyerBtn.setOnAction(e -> initializeLawyerLoginPage());
        ngoBtn.setOnAction(e -> initializeNGOLoginPage());
        govBtn.setOnAction(e -> initializeGPage());
        sosBtn.setOnAction(e -> initializeHPage());
        AboutUsBtn.setOnAction(e -> initializeAUPage());

        topBar.getChildren().addAll(logo, userBtn, lawyerBtn, ngoBtn, govBtn, spacer, AboutUsBtn,sosBtn);

        // -------- LEFT SECTION WITH SCROLL --------
        VBox lawCards = new VBox(15);
        lawCards.setPadding(new Insets(15));
        lawCards.setStyle("-fx-background-color: #fffefeff; -fx-background-radius: 10; -fx-border-color: #dcdcdc;");
        lawCards.getChildren().addAll(
                createLawCard("Indian Penal Code (IPC)", "The Indian Penal Code is the main criminal code of India."),
                createLawCard("Code of Criminal Procedure (CrPC)", "Procedure for administration of criminal law."),
                createLawCard("Constitution of India", "Supreme law laying the framework of India."),
                createLawCard("Family Law", "Includes Hindu Marriage Act, Muslim Personal Law etc."),
                createLawCard("Consumer Protection Act", "Safeguards consumer interests."),
                createLawCard("Cyber Law", "Regulates digital interactions and crimes.")
        );

        Label lawHeader = new Label("Basic Information About Laws");
        lawHeader.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        VBox lawInfoSection = new VBox(10, lawHeader, lawCards);

        ScrollPane scrollLawPane = new ScrollPane(lawInfoSection);
        scrollLawPane.setFitToWidth(true);
        scrollLawPane.setStyle("-fx-background-color: transparent;");

        // -------- ABOUT SECTION WITH SCROLL --------
        Label aboutTitle = new Label("About LawBridge Portal");
        aboutTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        Label aboutText = new Label(
                "LawBridge is a comprehensive legal portal bridging the gap between citizens and the legal system.\n\n"
                + "Provides access to legal info, connects users to lawyers, and interfaces with authorities and NGOs.\n\n"
                + "Helps in transparency, ease, and legal awareness.\n\n"
                + "Legal rights for everyone — accessible, accountable, and actionable."
        );
        aboutText.setWrapText(true);

        VBox aboutSection = new VBox(10, aboutTitle, aboutText);
        aboutSection.setPadding(new Insets(15));
        aboutSection.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10; -fx-border-color: #dcdcdc;");

        ScrollPane scrollAboutPane = new ScrollPane(aboutSection);
        scrollAboutPane.setFitToWidth(true);
        scrollAboutPane.setStyle("-fx-background-color: transparent;");

        VBox leftPane = new VBox(20, scrollLawPane, scrollAboutPane);
        leftPane.setPrefWidth(1000);
        VBox.setVgrow(scrollLawPane, Priority.ALWAYS);
        VBox.setVgrow(scrollAboutPane, Priority.ALWAYS);

        // -------- RIGHT PANEL --------
        VBox rightPanel = new VBox(20);
        rightPanel.setPadding(new Insets(15));
        rightPanel.setPrefWidth(450);
        rightPanel.setStyle("-fx-background-color: #cedff1ff; -fx-background-radius: 10;");

        Label quickActionsTitle = new Label("Quick Actions");
        quickActionsTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 16));

        Button ipcSearch = new Button("Search IPC Laws");
        ipcSearch.setMaxWidth(Double.MAX_VALUE);
        ipcSearch.setStyle("-fx-background-color: #020d40ff; -fx-text-fill: white;");
        ipcSearch.setOnAction(e -> searchIndianKanoon("IPC laws"));

        Label updatesTitle = new Label("Recent Updates");
        updatesTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        VBox updates = new VBox(10,
                new Label("✔ IPC 498A updated - Jan 15, 2025"),
                new Label("✔ Republic Day Holiday - Jan 26"),
                new Label("✔ Legal Aid Scheme Launched")
        );

        rightPanel.getChildren().addAll(quickActionsTitle, ipcSearch, new Separator(), updatesTitle, updates);

        // -------- MAIN LAYOUT --------

        HBox content = new HBox(30, leftPane, rightPanel);
        content.setPadding(new Insets(20));

        ScrollPane contentScroll = new ScrollPane(content);
        contentScroll.setFitToWidth(true);
        contentScroll.setFitToHeight(true);
        contentScroll.setStyle("-fx-background-color: transparent;");

        // -------- FOOTER --------
        VBox footer = new VBox(10);
        footer.setPadding(new Insets(15));
        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setStyle("-fx-background-color: #2F3C7E;");
        Label contact1 = new Label("Govt: MHA | MoL&J   | Schemes: NALSA, DLSA");
        Label contact2 = new Label("Contact: support@lawbridge.gov.in | 1800-123-4567");
        contact1.setTextFill(Color.WHITE);
        contact2.setTextFill(Color.WHITE);
        footer.getChildren().addAll(contact1, contact2);

        VBox root = new VBox(topBar, contentScroll, footer);
        VBox.setVgrow(contentScroll, Priority.ALWAYS);

        Scene scene = new Scene(root, 1550, 800);
        homeStage.setScene(scene);
        homeStage.show();
        return scene;
    }

    private void initializeUserLoginpage() {
        //UserDashboard form = new UserDashboard(homeStage);
        UserLogin form = new UserLogin(homeStage);
        userScene = form.createScene();
        homeStage.setScene(userScene);
    }

    private void initializeLawyerLoginPage() {
        LawyerLogin form = new LawyerLogin(homeStage);
        LawyerScene = form.createScene();
        homeStage.setScene(LawyerScene);
    }

    private void initializeNGOLoginPage() {
        NGOLogin form = new NGOLogin(homeStage);
        ngoScene = form.createScene();
        homeStage.setScene(ngoScene);
    }

    private void initializeGPage() {
        GovPortal form = new GovPortal(homeStage);
        gScene = form.createScene();
        homeStage.setScene(gScene);
    }

    private void initializeHPage() {
        SOS form = new SOS(homeStage);
        sosScene = form.creatScene();
        homeStage.setScene(sosScene);
    }

    private void initializeAUPage() {
        AboutUsPage form = new AboutUsPage(homeStage);
        AUScene = form.createScene();
        homeStage.setScene(AUScene);
    }

    private VBox createLawCard(String title, String description) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-background-radius: 6;");
        Label heading = new Label(title);
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label desc = new Label(description);
        desc.setWrapText(true);
        card.getChildren().addAll(heading, desc);
        return card;
    }

    private Button styledNavButton(String text, String colorHex) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: " + colorHex + "; -fx-text-fill: white; -fx-font-weight: bold;");
        button.setCursor(javafx.scene.Cursor.HAND);
        button.setMinWidth(160);
        button.setMinHeight(35);
        return button;
    }

    private void searchIndianKanoon(String query) {
        try {
            String encodedQuery = URLEncoder.encode(query, "UTF-8");
            String url = "https://indiankanoon.org/";
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Search Error");
            alert.setHeaderText("Unable to open search");
            alert.setContentText("There was a problem opening the Indian Kanoon website.");
            alert.showAndWait();
        }
    }
}
