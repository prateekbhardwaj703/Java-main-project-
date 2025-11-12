import java.awt.*;
import java.awt.event.*;

public class TravelChatBotGUI extends Frame implements ActionListener {

    Label locationLabel, budgetLabel, climateLabel, choiceLabel;
    TextField locationField, budgetField, climateField, choiceField;
    Button submitButton;
    TextArea resultArea;

    TravelChatBotGUI() {
        setTitle("Travel ChatBot ");
        setSize(420, 500);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);

        locationLabel = new Label("Are you in India or a Foreigner?");
        locationField = new TextField(20);

        budgetLabel = new Label("Enter Budget (INR):");
        budgetField = new TextField(20);

        climateLabel = new Label("Preferred Climate (warm/cold/pleasant):");
        climateField = new TextField(20);

        choiceLabel = new Label("Interest (mountains/plains/forts/natural beauty):");
        choiceField = new TextField(20);

        submitButton = new Button("Get Recommendation");
        submitButton.addActionListener(this);

        resultArea = new TextArea(7, 45);
        resultArea.setEditable(false);
        resultArea.setBackground(new Color(245, 245, 245));

        add(locationLabel);
        add(locationField);
        add(budgetLabel);
        add(budgetField);
        add(climateLabel);
        add(climateField);
        add(choiceLabel);
        add(choiceField);
        add(submitButton);
        add(resultArea);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            String location = locationField.getText().trim().toLowerCase();
            int budget = Integer.parseInt(budgetField.getText().trim());
            String climate = climateField.getText().trim().toLowerCase();
            String choice = choiceField.getText().trim().toLowerCase();

            String recommendation = "";

            if (!location.equals("india") && !location.equals("foreigner")) {
                resultArea.setText("Please enter 'India' or 'Foreigner' for location.");
                return;
            }

            if (budget < 5000) {
                recommendation = "Try a local trip or nearby city!";
            } else if (budget < 10000) {
                if (choice.contains("mountain") && climate.contains("cold")) {
                    recommendation = "Visit Manali, Himachal Pradesh";
                } else if (choice.contains("fort")) {
                    recommendation = "Visit Jaipur, Rajasthan - Amer Fort";
                } else if (choice.contains("natural")) {
                    recommendation = "Munnar, Kerala – Tea gardens & peaceful weather";
                } else {
                    recommendation = "Rishikesh or Haridwar for spiritual plains";
                }
            } else {
                if (choice.contains("mountain") && climate.contains("cold")) {
                    recommendation = "Leh-Ladakh – Stunning Himalayan beauty";
                } else if (choice.contains("fort")) {
                    recommendation = "Royal Rajasthan tour – Udaipur, Jodhpur, Chittorgarh";
                } else if (choice.contains("natural")) {
                    recommendation = "Andaman or Meghalaya – Exotic natural beauty";
                } else {
                    recommendation = "Delhi, Agra, Varanasi – Cultural Tour";
                }
            }

            if (location.equals("foreigner")) {
                recommendation = "As a foreign visitor, you may need a visa.\n" + recommendation;
            }

            int accommodation = (int)(budget * 0.4);
            int food = (int)(budget * 0.3);
            int travel = budget - accommodation - food;

            recommendation += "\n\nEstimated Budget Breakdown:\n";
            recommendation += "Accommodation: ₹" + accommodation + "\n";
            recommendation += "Food: ₹" + food + "\n";
            recommendation += "Travel: ₹" + travel;

            resultArea.setText("Recommendation:\n" + recommendation);

            // Clear inputs
            locationField.setText("");
            budgetField.setText("");
            climateField.setText("");
            choiceField.setText("");

        } catch (NumberFormatException ex) {
            resultArea.setText("Please enter a valid number for budget.");
        }
    }

    public static void main(String[] args) {
        new TravelChatBotGUI();
    }
}