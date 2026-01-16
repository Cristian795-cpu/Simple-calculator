package org.example.demo;

public class Calculator implements Operations {

    //Attributes
    private float number1;
    private float number2;
    private String operator; //Falta implementarlo a este codigo. Modificar los metodos
    private float result;

    //Builder
    public Calculator() {
        this.number1 = number1;
        this.number2 = number2;
        this.result = result;
    }

    //Getters and Setters
    public float getNumber1() {
        return number1;
    }

    public void setNumber1(float number1, String text) {
        for(int i = 0; text.length() == i; i++) {
            if(text.charAt(i) == '+' || text.charAt(i) == '-') {

            }
        }
        //this.number1 = number1;
    }

    public float getNumber2() {
        return number2;
    }

    public void setNumber2(float number2) {
        this.number2 = number2;
    }

    public float getResult() {
        return result;
    }

    public void setResult(float result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "Calculator{" +
                "number1=" + number1 +
                ", number2=" + number2 +
                ", result=" + result +
                '}';
    }

    //Implements
    @Override
    public String addition(float number1, float number2) {
        float operating = number1 + number2;
        String addition = String.valueOf(operating);
        return addition;
    }

    @Override
    public String subtraction(float number1, float number2) {
        float operating = number1 - number2;
        String subtraction = String.valueOf(operating);
        return subtraction;
    }

    @Override
    public String multiplication(float number1, float number2) {
        float operating = number1 * number2;
        String multiplication = String.valueOf(operating);
        return multiplication;
    }

    @Override
    public String division(float number1, float number2) {
        float operating = number1 / number2;
        String division = String.valueOf(operating);
        return division;
    }

}
