package Fitness;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BMICalculator extends JFrame {
    private JTextField weightField, heightField;
    private JLabel resultLabel;

    public BMICalculator() {
        setTitle("BMI Calculator");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(HIDE_ON_CLOSE);

        setLayout(new GridLayout(4, 2, 5, 5));
        add(new JLabel("Weight (kg):"));
        weightField = new JTextField();
        add(weightField);

        add(new JLabel("Height (m):"));
        heightField = new JTextField();
        add(heightField);

        JButton calculateButton = new JButton("Calculate");
        add(calculateButton);

        resultLabel = new JLabel("BMI: ");
        add(resultLabel);

        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double weight = Double.parseDouble(weightField.getText());
                double height = Double.parseDouble(heightField.getText());
                double bmi = weight / (height * height);
                resultLabel.setText("BMI: " + String.format("%.2f", bmi));
            }
        });
    }
}
