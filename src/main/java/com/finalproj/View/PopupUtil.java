package com.finalproj.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.BoxBlur;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class PopupUtil {

    public static void showCardPopup(StackPane stackPaneRoot, String messageText, Runnable onClose) {
        Region backgroundContent = (Region) stackPaneRoot.getChildren().get(0); // assumes main content is index 0

        // Apply blur to background
        BoxBlur blur = new BoxBlur(8, 8, 3);
        backgroundContent.setEffect(blur);

        // Overlay layer
        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.3);");
        overlay.setAlignment(Pos.CENTER);
        overlay.setPrefSize(stackPaneRoot.getWidth(), stackPaneRoot.getHeight());

        // Card box
        VBox card = new VBox(20);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(420);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 18;" +
                "-fx-border-radius: 18;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 20, 0.3, 0, 8);"
        );

        Label message = new Label(messageText);
        message.setWrapText(true);
        message.setFont(Font.font("System", FontWeight.BOLD, 16));
        message.setMaxWidth(360);
        message.setAlignment(Pos.CENTER);

        Button okBtn = new Button("OK");
        okBtn.setStyle("-fx-background-color: #2F3C7E; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 8 20;");
        okBtn.setOnAction(ev -> {
            backgroundContent.setEffect(null);
            stackPaneRoot.getChildren().remove(overlay);
            if (onClose != null) onClose.run();
        });

        card.getChildren().addAll(message, okBtn);
        overlay.getChildren().add(card);

        stackPaneRoot.getChildren().add(overlay);
    }
}
