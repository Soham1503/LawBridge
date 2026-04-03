package com.finalproj.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import com.finalproj.Model.User;

public class LawyerReview {

    Stage lawyer2Stage;
    private User selectedUser;

    public LawyerReview(Stage lawyer2Stage, User selectedUser) {
        this.lawyer2Stage = lawyer2Stage;
        this.selectedUser = selectedUser;
    }

    public Scene createScene() {
        BorderPane root = new BorderPane();

        // Top Bar
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #2F3C7E; -fx-padding: 15;");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setSpacing(20);

        Label title = new Label("Case Details");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 24)); // increased from 22
        title.setTextFill(Color.WHITE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: white; -fx-text-fill: #2F3C7E; -fx-font-weight: bold; -fx-border-radius: 8; -fx-background-radius: 8;");
        backBtn.setOnAction(e -> {
            LawyerDashboard dashboard = new LawyerDashboard(lawyer2Stage);
            Scene dashboardScene = dashboard.CreateScene();
            lawyer2Stage.setScene(dashboardScene);
        });

        topBar.getChildren().addAll(title, spacer, backBtn);

        VBox content = new VBox(20);
        content.setPadding(new Insets(20));

        Label caseMeta = new Label("Case ID: #2025-0011   ●   Status: Active   ●   Last Updated: Jan 18, 2025");
        caseMeta.setTextFill(Color.GRAY);
        VBox caseSection = new VBox(5, caseMeta);
        caseSection.setStyle("-fx-padding: 10;");

        TitledPane clientInfo = new TitledPane(
                "Client Information", createGrid(
                "Full Name", selectedUser.getFullName(),
                "Contact Number", selectedUser.getPhone(),
                "Email Address", selectedUser.getEmail(),
                "Address", selectedUser.getAddress(),
                "Date of Crime", selectedUser.getDate(),
                "Time", selectedUser.getTime()
        ));
        clientInfo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20)); // increased from 18

        TitledPane caseInfo = new TitledPane("Case Information", createGrid(
                "Case Type", selectedUser.getChooseCase(),
                "Location", selectedUser.getLocation(),
                "Case Description", selectedUser.getDescription()
        ));
        caseInfo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20)); // increased from 18

        VBox suspectsBox = new VBox(10);
        suspectsBox.getChildren().addAll(
                createContactCard(selectedUser.getSuspectinfo(), "Driver of the other vehicle", "+1 (888) 567-8543", "Insurance: ABC Insurance Co.")
        );
        TitledPane suspectsPane = new TitledPane("Possible Suspects", suspectsBox);
        suspectsPane.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20)); // increased from 18

        VBox witnessBox = new VBox(10);
        witnessBox.getChildren().addAll(
                createContactCard(selectedUser.getEvidence(), "Pedestrian witness", "+1 (888) 345-7690", "Saw the accident occur, willing to testify")
        );
        TitledPane witnessesPane = new TitledPane("Witnesses", witnessBox);
        witnessesPane.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20)); // increased from 18

        HBox evidenceBox = new HBox(40);
        evidenceBox.getChildren().addAll(
                createEvidenceCard("Accident Scene Photo 1", "Scene Photos", "5 photos from accident scene"),
                createEvidenceCard("Medical Records", "Hospital records and X-rays", "Medical Documentation"),
                createEvidenceCard("Vehicle Photos", "Damage assessment photos", "Vehicle Damage")
        );
        TitledPane evidencePane = new TitledPane("Evidence", evidenceBox);
        evidencePane.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20)); // increased from 18

        VBox policeReport = new VBox(10);
        policeReport.setPadding(new Insets(10));
        policeReport.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ccc;");

        policeReport.getChildren().addAll(
                labelWithFont("Police Report"),
                labelWithFont("Report Number: PR-2025-001234"),
                labelWithFont("Officer: Officer James Wilson"),
                labelWithFont("Date Filed: January 10, 2025"),
                labelWithFont("Status: Filed - Complete"),
                labelWithFont("Report Summary: Rear-end collision at intersection of Main St and 5th Ave. Vehicle 1 (Anderson) was stopped at red light when struck by Vehicle 2 (Smith). No citations issued pending investigation.")
        );

        HBox buttonRow = new HBox(15);
        buttonRow.setAlignment(Pos.CENTER_LEFT);

        Button downloadBtn = new Button("⬇ Download Full Report");
        downloadBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-weight: bold;");
        downloadBtn.setOnAction(e -> saveReport(lawyer2Stage));

        Button meetingBtn = new Button("📅 Schedule Meeting");
        meetingBtn.setStyle("-fx-background-color: #00b894; -fx-text-fill: white; -fx-font-weight: bold;");
        meetingBtn.setOnAction(e -> {
            showAlert(Alert.AlertType.INFORMATION, "Schedule Meeting", "Meeting scheduler will open soon.");
        });

        buttonRow.getChildren().addAll(downloadBtn, meetingBtn);
        policeReport.getChildren().add(buttonRow);

        content.getChildren().addAll(
                caseSection,
                clientInfo,
                caseInfo,
                suspectsPane,
                witnessesPane,
                evidencePane,
                policeReport
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: white;");

        root.setTop(topBar);
        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1550, 800);
        return scene;
    }

    private void saveReport(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Report");
        fileChooser.setInitialFileName("Police_Report_2025.txt");

        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Police Report #2025-001234\n");
                writer.write("Officer: Officer James Wilson\n");
                writer.write("Date Filed: January 10, 2025\n");
                writer.write("Status: Filed - Complete\n\n");
                writer.write("Report Summary:\n");
                writer.write("Rear-end collision at intersection of Main St and 5th Ave.\n");
                writer.write("Vehicle 1 (Anderson) was stopped at red light when struck by Vehicle 2 (Smith).\n");
                writer.write("No citations issued pending investigation.\n");
                showAlert(Alert.AlertType.INFORMATION, "Download Complete", "Report saved successfully.");
            } catch (IOException ex) {
                showAlert(Alert.AlertType.ERROR, "Error Saving File", "Could not save file:\n" + ex.getMessage());
            }
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private GridPane createGrid(String... args) {
        GridPane grid = new GridPane();
        grid.setVgap(5);
        grid.setHgap(20);
        grid.setStyle("-fx-padding: 10;");
        for (int i = 0; i < args.length; i += 2) {
            Label key = new Label(args[i] + ":");
            key.setFont(Font.font("Arial", FontWeight.BOLD, 14)); // increased from 12
            Label value = new Label(args[i + 1]);
            value.setFont(Font.font("Arial", 14)); // increased from 12
            grid.addRow(i / 2, key, value);
        }
        return grid;
    }

    private VBox createContactCard(String name, String role, String phone, String notes) {
        VBox box = new VBox(
                labelWithFont("👤 " + name),
                labelWithFont("Role: " + role),
                labelWithFont("Phone: " + phone),
                labelWithFont("Statement: " + notes)
        );
        box.setStyle("-fx-padding: 10; -fx-border-color: #ccc; -fx-background-color: #ffffff; -fx-border-radius: 8;");
        return box;
    }

    private VBox createEvidenceCard(String title, String subtitle, String details) {
        VBox card = new VBox(
                labelWithFont(title),
                labelWithFont(subtitle),
                labelWithFont(details)
        );
        card.setStyle("-fx-padding: 10; -fx-border-color: #ccc; -fx-background-color: #f0f4ff; -fx-border-radius: 8;");
        return card;
    }

    private Label labelWithFont(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", 14)); // increased from 12
        return label;
    }
}
