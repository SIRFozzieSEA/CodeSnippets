package com.codef.applets;

import javax.swing.*;
import java.awt.*;

public class SleepCalculator extends JFrame {

	private static final long serialVersionUID = -8645520150463990450L;
	
	private JComboBox<Integer> hourBox;
	private JComboBox<Integer> minuteBox;
	private JComboBox<String> ampmBox;
	private JTextField sleepField;
	private JLabel resultLabel;

	public SleepCalculator() {

		setTitle("Sleep Calculator");
		setSize(420, 340);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		// Main panel with additional spacing and padding
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(7, 1, 10, 10));

		panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

		// Wake-up time label
		panel.add(new JLabel("What time do you need to wake up?"));

		// Time selection controls
		JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

		hourBox = new JComboBox<>();
		minuteBox = new JComboBox<>();
		ampmBox = new JComboBox<>(new String[] { "AM", "PM" });

		// Populate hour dropdown
		for (int i = 1; i <= 12; i++) {
			hourBox.addItem(i);
		}

		// Populate minute dropdown
		for (int i = 0; i < 60; i++) {
			minuteBox.addItem(i);
		}

		// Display minutes using two digits (00-59)
		minuteBox.setRenderer(new DefaultListCellRenderer() {

			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
					boolean cellHasFocus) {

				super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

				if (value != null) {
					setText(String.format("%02d", value));
				}

				return this;
			}
		});

		timePanel.add(hourBox);
		timePanel.add(new JLabel(":"));
		timePanel.add(minuteBox);
		timePanel.add(ampmBox);

		panel.add(timePanel);

		// Desired sleep duration label
		panel.add(new JLabel("How many hours of sleep?"));

		// Sleep duration input
		sleepField = new JTextField("8");
		panel.add(sleepField);

		// Calculate button
		JButton calculateButton = new JButton("Calculate Bedtime");

		panel.add(calculateButton);

		// Result display
		resultLabel = new JLabel("Your bedtime will appear here.", SwingConstants.CENTER);

		panel.add(resultLabel);

		// Button action
		calculateButton.addActionListener(e -> calculateBedtime());

		add(panel);
	}

	private void calculateBedtime() {

		try {

			int hour = (int) hourBox.getSelectedItem();
			int minute = (int) minuteBox.getSelectedItem();

			String ampm = (String) ampmBox.getSelectedItem();

			double sleepHours = Double.parseDouble(sleepField.getText().trim());

			// Validate sleep duration
			if (!Double.isFinite(sleepHours) || sleepHours <= 0 || sleepHours > 24) {

				throw new IllegalArgumentException("Sleep hours must be greater than 0 and no more than 24.");
			}

			// Convert wake-up time to minutes after midnight
			int wakeMinutes = (hour % 12) * 60 + minute;

			if (ampm.equals("PM")) {
				wakeMinutes += 720;
			}

			// Convert desired sleep duration to minutes
			int sleepMinutes = (int) Math.round(sleepHours * 60);

			// Work backwards to calculate bedtime
			int bedtimeMinutes = (wakeMinutes - sleepMinutes + 1440) % 1440;

			// Convert minutes back to hour and minute
			int bedHour = bedtimeMinutes / 60;
			int bedMinute = bedtimeMinutes % 60;

			// Determine AM or PM
			String bedAmPm = bedHour >= 12 ? "PM" : "AM";

			// Convert to 12-hour format
			int displayHour = bedHour % 12;

			if (displayHour == 0) {
				displayHour = 12;
			}

			// Format final result
			String result = String.format("Bedtime: %d:%02d %s", displayHour, bedMinute, bedAmPm);

			resultLabel.setText(result);

		} catch (NumberFormatException ex) {

			JOptionPane.showMessageDialog(this, "Please enter a valid decimal number of hours.", "Invalid Input",
					JOptionPane.ERROR_MESSAGE);

		} catch (IllegalArgumentException ex) {

			JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
		}
	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> {
			SleepCalculator app = new SleepCalculator();
			app.setVisible(true);
		});
	}
}