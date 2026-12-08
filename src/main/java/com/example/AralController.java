package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import java.util.List;

public class AralController {

    @FXML
    private Button aboutBtn;

    @FXML
    private CheckBox compassCheck;

    @FXML
    private Button exitBtn;

    @FXML
    private TextField headcountField;

    @FXML
    private CheckBox headlampCheck;

    @FXML
    private CheckBox raincoatCheck;

    @FXML
    private Button saveBtn;

    @FXML
    private CheckBox tikingoleCheck;

    @FXML
    private ComboBox<String> tourCombo;

    @FXML
    void initialize() {
        System.out.println("Működik");
        List<String> tourList = Store.readContent();
        tourCombo.getItems().addAll(tourList);
    }

    @FXML
    void onClickAboutBtn(ActionEvent event) {

    }

    @FXML
    void onClickExitBtn(ActionEvent event) {

    }

    @FXML
    void onClickSaveBtn(ActionEvent event) {

    }

}
