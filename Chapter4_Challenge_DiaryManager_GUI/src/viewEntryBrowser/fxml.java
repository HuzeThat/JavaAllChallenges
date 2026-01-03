<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<VBox xmlns:fx="http://javafx.com/fxml" fx:controller="com.yourcompany.diarymanager.controller.EntryBrowserController" spacing="10" padding="10">
    <Label text="Your Diary Entries:" style="-fx-font-size: 16px;"/>
    <ListView fx:id="entryList" prefHeight="400" />
    <Button text="Refresh" onAction="#refreshEntries" />
</VBox>
