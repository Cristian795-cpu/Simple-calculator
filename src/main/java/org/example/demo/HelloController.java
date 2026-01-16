package org.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Button numberButton1;

    @FXML
    private Button numberButton2;

    @FXML
    private Button numberButton3;

    @FXML
    private Button numberButton4;

    @FXML
    private Button numberButton5;

    @FXML
    private Button numberButton6;

    @FXML
    private Button numberButton7;

    @FXML
    private Button numberButton8;

    @FXML
    private Button numberButton9;

    @FXML
    private Button numberButton0;

    @FXML
    private Button numberButtonFloat;



    @FXML
    private Label labelText;

    @FXML
    protected void onNumberButtonClick7(ActionEvent event) {
            if(labelText== null) {
                labelText.setText(numberButton7.getText());
            }
            else {
                String text = labelText.getText();
                labelText.setText(text + numberButton7.getText());
            }

    }

    @FXML
    protected void onNumberButtonClick8(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton8.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton8.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick9(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton9.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton9.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick4(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton4.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton4.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick5(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton5.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton5.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick6(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton6.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton6.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick1(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton1.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton1.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick2(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton2.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton2.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick3(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton3.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton3.getText());
        }

    }

    @FXML
    protected void onNumberButtonClick0(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButton0.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButton0.getText());
        }

    }

    @FXML
    protected void onNumberButtonClickFloat(ActionEvent event) {
        if(labelText== null) {
            labelText.setText(numberButtonFloat.getText());
        }
        else {
            String text = labelText.getText();
            labelText.setText(text + numberButtonFloat.getText());
        }

    }
}
