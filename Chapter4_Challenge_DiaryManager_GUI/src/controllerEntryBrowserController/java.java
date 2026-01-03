package com.yourcompany.diarymanager.controller;

//import com.yourcompany.diarymanager.service.FileIOService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

import java.io.IOException;
import java.util.List;

public class java {

    @FXML
    private ListView<DiaryEntry> entryList;

    private final ObservableList<DiaryEntry> entries = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        refreshEntries();
    }

    @FXML
    private void refreshEntries() {
        List<DiaryEntry> loaded = FileIOService.loadEntries();
        entries.setAll(loaded);
        entryList.setItems(entries);
    }
}