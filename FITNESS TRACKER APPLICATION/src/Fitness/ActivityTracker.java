package Fitness;

import javax.swing.*;
import java.awt.*;

public class ActivityTracker extends JFrame {
    private JComboBox<String> activityComboBox;
    private JTextField timeField;
    private JTextArea activityLogArea;

    public ActivityTracker() {
        setTitle("Activity Tracker");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(HIDE_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        activityComboBox = new JComboBox<>(new String[]{"Select Activity", "Cycling", "Walking", "Jogging"});
        inputPanel.add(new JLabel("Activity:"));
        inputPanel.add(activityComboBox);

        timeField = new JTextField();
        inputPanel.add(new JLabel("Time (minutes):"));
        inputPanel.add(timeField);

        JButton addButton = new JButton("Add Activity");
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        activityLogArea = new JTextArea();
        activityLogArea.setEditable(false);
        add(new JScrollPane(activityLogArea), BorderLayout.CENTER);

        // Button action to add activity
        addButton.addActionListener(e -> addActivity());
    }

    private void addActivity() {
        String activity = (String) activityComboBox.getSelectedItem();
        String timeText = timeField.getText();

        try {
            int time = Integer.parseInt(timeText);
            int caloriesBurned = calculateCalories(activity, time);

            // Append activity to text area
            activityLogArea.append(activity + " for " + time + " minutes: " + caloriesBurned + " calories burned\n");

            // Clear the input field
            timeField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for time.");
        }
    }

    private int calculateCalories(String activity, int time) {
        int caloriesPerMinute = switch (activity) {
            case "Cycling" -> 8;
            case "Walking" -> 4;
            case "Jogging" -> 10;
            default -> 0;
        };
        return caloriesPerMinute * time;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ActivityTracker().setVisible(true));
    }
}
