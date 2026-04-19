package Fitness;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 

public class FitnessTrackerApp extends JFrame {

    public FitnessTrackerApp() {
        setTitle("Fitness and Health Tracker");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setUndecorated(true); // Remove default window borders

        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Load and scale background image to match screen size
        ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("/images/background1.jpg"));
        Image backgroundImg = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(backgroundImg));
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // Custom top border with close button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(screenWidth, 40));
        topPanel.setBackground(new Color(45, 45, 45)); // Dark color for top border

        // Add close button to top panel with "X" symbol
        JButton closeButton = new JButton("X");
        closeButton.setPreferredSize(new Dimension(40, 40));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Arial", Font.BOLD, 25)); // Set a larger font for "X"
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Hand cursor on hover
        closeButton.addActionListener(e -> System.exit(0)); // Close app on click

        // Hover effect to highlight the "X" button
        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeButton.setForeground(Color.RED); // Red color on hover
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeButton.setForeground(Color.WHITE); // Revert to white on exit
            }
        });

        // Align close button to the right of the top panel
        topPanel.add(closeButton, BorderLayout.EAST);
        background.add(topPanel, BorderLayout.NORTH);

        // Panel for feature buttons (aligned at top)
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 25)); // Horizontal layout at the top
        iconPanel.setOpaque(false);  // Make panel transparent to show background

        // Add Feature Buttons with resized icons
        addFeatureButton(iconPanel, "BMI Calculator", "/images/bmi_icon.png", new BMICalculator(), 50, 50);
        addFeatureButton(iconPanel, "Goal Tracker", "/images/goal_icon.png", new GoalTracker(), 50, 50);
        addFeatureButton(iconPanel, "Health Recommendations", "/images/health_icon.png", new HealthRecommendations(), 50, 50);
        addFeatureButton(iconPanel, "Activity Tracker", "/images/activity_icon.png", new ActivityTracker(), 50, 50);

        // Add icon panel to the background below the top panel
        background.add(iconPanel, BorderLayout.CENTER);
    }

    private void addFeatureButton(JPanel panel, String title, String iconPath, JFrame featureFrame, int iconWidth, int iconHeight) {
        // Load and scale icon image
        ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
        Image scaledIconImg = icon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledIconImg);

        JButton button = new JButton(title, scaledIcon);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setOpaque(false);  // Make button background transparent
        button.setContentAreaFilled(false);  // Ensure button does not cover with a background color
        button.setBorderPainted(false);  // Remove button border
        button.setForeground(Color.WHITE);  // Set button text color to white

        button.addActionListener(e -> featureFrame.setVisible(true));
        panel.add(button);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FitnessTrackerApp().setVisible(true));
    }
}
