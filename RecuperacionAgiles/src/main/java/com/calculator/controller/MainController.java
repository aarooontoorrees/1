
package com.calculator.controller;

import com.calculator.service.CalculatorService;
import com.calculator.view.CalculatorView;

public class MainController {

    public static void main(String[] args){

        CalculatorService service = new CalculatorService();
        CalculatorView view = new CalculatorView();

        view.factorial.addActionListener(e -> {
            double r = service.factorial(5);
            view.display.setText(String.valueOf(r));
        });

        view.power.addActionListener(e -> {
            double r = service.power(2,3);
            view.display.setText(String.valueOf(r));
        });

        view.circ.addActionListener(e -> {
            double r = service.circumference(5);
            view.display.setText(String.valueOf(r));
        });

        view.setVisible(true);
    }

}
