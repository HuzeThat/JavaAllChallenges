//package com.yourcompany.diarymanager.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import java.io.IOException;

public class java {

    @FXML
    private BorderPane rootPane;

    @FXML
    public void initialize() {
        loadEntryBrowser();
    }

    @FXML
    private void loadEntryBrowser() {
        loadView("EntryBrowser.fxml");
    }

    @FXML
    private void loadEntryEditor() {
        loadView("EntryEditor.fxml");
    }

    private void loadView(String fxml) {
        try {
            Pane view = FXMLLoader.load(getClass().getResource("/com/yourcompany/diarymanager/view/" + fxml));
            rootPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

