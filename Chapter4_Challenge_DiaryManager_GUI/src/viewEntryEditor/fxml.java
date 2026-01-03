<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<VBox xmlns:fx="http://javafx.com/fxml" fx:controller="com.yourcompany.diarymanager.controller.EntryEditorController" spacing="10" padding="10">
    <Label text="New Diary Entry" style="-fx-font-size: 16px;"/>
    <TextField fx:id="titleField" promptText="Title"/>
    <TextArea fx:id="contentArea" promptText="Write your thoughts..." prefHeight="400"/>
    <Button text="Save Entry" onAction="#saveEntry"/>
</VBox>

