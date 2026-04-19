package Fitness;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GoalTracker extends JFrame {
    private JTextField goalField;
    private JTextField stepsField;
    private JLabel progressLabel;
    private JProgressBar progressBar;
    private int stepGoal = 0;
    private int totalSteps = 0;

    public GoalTracker() {
        setTitle("Goal Tracker");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        
        // Set up the main panel with padding and vertical layout
        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        
        // Title Label
        JLabel titleLabel = new JLabel("Daily Step Goal Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        
        mainPanel.add(Box.createVerticalStrut(10)); // Spacer
        
        // Goal input panel
        JPanel goalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        goalPanel.add(new JLabel("Set Daily Step Goal:"));
        goalField = new JTextField(10);
        goalPanel.add(goalField);

        JButton setGoalButton = new JButton("Set Goal");
        goalPanel.add(setGoalButton);
        mainPanel.add(goalPanel);

        // Action for setting the goal
        setGoalButton.addActionListener(e -> {
            try {
                stepGoal = Integer.parseInt(goalField.getText());
                totalSteps = 0; // Reset steps on new goal
                updateProgress();
                JOptionPane.showMessageDialog(GoalTracker.this, "Goal set to " + stepGoal + " steps.");
                goalField.setText(""); // Clear input
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(GoalTracker.this, "Please enter a valid step goal.");
            }
        });

        mainPanel.add(Box.createVerticalStrut(10)); // Spacer
        
        // Steps input panel
        JPanel stepsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        stepsPanel.add(new JLabel("Enter Steps Taken:"));
        stepsField = new JTextField(10);
        stepsPanel.add(stepsField);

        JButton updateStepsButton = new JButton("Add Steps");
        stepsPanel.add(updateStepsButton);
        mainPanel.add(stepsPanel);

        // Action for adding steps
        updateStepsButton.addActionListener(e -> {
            try {
                int steps = Integer.parseInt(stepsField.getText());
                totalSteps += steps; // Update steps
                updateProgress();
                stepsField.setText(""); // Clear input
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(GoalTracker.this, "Please enter a valid number for steps.");
            }
        });

        mainPanel.add(Box.createVerticalStrut(15)); // Spacer
        
        // Progress label and progress bar
        progressLabel = new JLabel("Progress: 0% (0/0 steps)", SwingConstants.CENTER);
        progressLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        progressLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(progressLabel);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(76, 175, 80)); // Green color for progress bar
        mainPanel.add(progressBar);

        add(mainPanel);
    }

    private void updateProgress() {
        if (stepGoal > 0) {
            int progress = Math.min(100, (int) ((double) totalSteps / stepGoal * 100)); // Calculate progress as percentage
            progressLabel.setText(String.format("Progress: %d%% (%d/%d steps)", progress, totalSteps, stepGoal));
            progressBar.setValue(progress);
        } else {
            progressLabel.setText("Please set a step goal first.");
            progressBar.setValue(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GoalTracker().setVisible(true);
        });
    }
}
