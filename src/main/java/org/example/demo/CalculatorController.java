package org.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CalculatorController {

    Calculator calculator = new Calculator();

    @FXML
    private Button deleteNumber;

    @FXML
    private Label labelText;

    @FXML
    protected void onNumberButtonClick(ActionEvent event) {
        Button buttonNumber = (Button) event.getSource();
        String text = labelText.getText();

        if(labelText== null) {
            labelText.setText(buttonNumber.getText());
        }

        else if (text.length() == '+' || text.length() == '-' || text.length() == 'X' || text.length() == '/') {
            return;
        }

        else {
            labelText.setText(text + buttonNumber.getText());
        }

    }

    @FXML
    protected void onDeleteNumberButtonClick(ActionEvent event) {
        char data[] = {};
        String text = labelText.getText();

        for (int i = 0; i < text.length(); i++) {
            data[i] = text.charAt(i);
        }

        for  (int i = 0; i < data.length; i++) {
            labelText.setText(data[i] + "");
        }

        labelText.setText(data[data.length - 1] + "");

    }



}
