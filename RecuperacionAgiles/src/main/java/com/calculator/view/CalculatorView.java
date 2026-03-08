
package com.calculator.view;

import javax.swing.*;
import java.awt.*;

public class CalculatorView extends JFrame {

    public JLabel display = new JLabel("0");

    public JButton factorial = new JButton("!");
    public JButton power = new JButton("Exp");
    public JButton circ = new JButton("Circ");

    public CalculatorView(){

        setTitle("Calculator");
        setSize(300,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(4,1));

        display.setHorizontalAlignment(SwingConstants.CENTER);

        add(display);
        add(factorial);
        add(power);
        add(circ);

    }

}
