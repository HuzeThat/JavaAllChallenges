package com.yourcompany.diarymanager.controller;

import com.yourcompany.diarymanager.model.DiaryEntry;
import com.yourcompany.diarymanager.service.FileIOService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDateTime;

public class EntryEditorController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea contentArea;

    @FXML
    private void saveEntry() {
        DiaryEntry entry = new DiaryEntry(
                titleField.getText(),
                contentArea.getText(),
                LocalDateTime.now()
        );
        try {
            FileIOService.saveEntry(entry);
            showAlert("Entry Saved", "Your diary entry was saved successfully.");
        } catch (IOException e) {
            showAlert("Error", "Failed to save entry: " + e.getMessage());
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
