package Fitness;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class HealthRecommendations extends JFrame {
    private JLabel recommendationLabel;
    private JComboBox<String> ageGroupComboBox;
    private Map<String, String[]> healthTips;

    public HealthRecommendations() {
 
        setTitle("Health Recommendations");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(HIDE_ON_CLOSE);

        healthTips = new HashMap<>();
        healthTips.put("Below 18", new String[]{
                "Engage in at least 1 hour of physical activity daily.",
                "Focus on sports or outdoor activities for fitness.",
                "Limit screen time to maintain mental well-being.",
                "Include calcium and protein-rich foods for growth."
        });
        healthTips.put("18-30", new String[]{
                "Exercise regularly, focusing on strength and cardio.",
                "Maintain a balanced diet with fruits and vegetables.",
                "Stay hydrated and limit caffeine.",
                "Manage stress through hobbies or meditation."
        });
        healthTips.put("30-50", new String[]{
                "Aim for at least 150 minutes of moderate exercise weekly.",
                "Include more fiber in your diet to improve digestion.",
                "Practice stress management and get quality sleep.",
                "Check bone health with calcium and vitamin D."
        });
        healthTips.put("50 and above", new String[]{
                "Include low-impact exercises like walking or swimming.",
                "Maintain regular check-ups and monitor blood pressure.",
                "Eat smaller, frequent meals rich in fiber and protein.",
                "Stay socially active to support mental health."
        });

        setLayout(new BorderLayout());

        ageGroupComboBox = new JComboBox<>(new String[]{"Below 18", "18-30", "30-50", "50 and above"});
        add(ageGroupComboBox, BorderLayout.NORTH);

        recommendationLabel = new JLabel("Select age group and click 'Get Recommendation'.", SwingConstants.CENTER);
        add(recommendationLabel, BorderLayout.CENTER);

        JButton recommendButton = new JButton("Get Recommendation");
        add(recommendButton, BorderLayout.SOUTH);

        recommendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String ageGroup = (String) ageGroupComboBox.getSelectedItem();
                Random rand = new Random();
                String[] tips = healthTips.get(ageGroup);
                String recommendation = tips[rand.nextInt(tips.length)];
                recommendationLabel.setText(recommendation);
            }
        });
    }
}
