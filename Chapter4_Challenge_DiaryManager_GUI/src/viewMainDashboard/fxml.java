<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.control.*?>
<BorderPane fx:controller="com.yourcompany.diarymanager.controller.MainController"
            xmlns:fx="http://javafx.com/fxml" prefWidth="800" prefHeight="600">
    <top>
        <ToolBar>
            <Button text="Browse Entries" onAction="#loadEntryBrowser"/>
            <Button text="Write New Entry" onAction="#loadEntryEditor"/>
        </ToolBar>
    </top>
    <center>
        <Label text="Welcome to Diary Manager" style="-fx-font-size: 18px;"/>
    </center>
</BorderPane>

