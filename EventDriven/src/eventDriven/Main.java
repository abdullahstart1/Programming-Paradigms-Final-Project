package eventDriven;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		boolean flag = false; // Flag to check if valid input has been received
		int numberOfTargetMuscles = 0;
		String exercise;
		ArrayList<ExtendedPanel> panels = new ArrayList<>();
		ArrayList<String> exercisesType = new ArrayList<>();
		// Loop to get a valid number of target muscle exercises from the user

		while (flag == false) {
			flag = true;
			try {
				String input = JOptionPane.showInputDialog("Enter the number of muscle target exercises (1-5)");
				if (input == null) {
					// User pressed cancel
					JOptionPane.showMessageDialog(null, "Operation cancelled.");
					return;
				}
				numberOfTargetMuscles = Integer.parseInt(input);
				if (numberOfTargetMuscles <= 0 || numberOfTargetMuscles > 5) {
					JOptionPane.showMessageDialog(null, "Enter an integer between 1 and 5");
					flag = false;
				}
			} catch (NumberFormatException e) { // Handle invalid input that is not an integer
				JOptionPane.showMessageDialog(null, "Enter an integer between 1 and 5");
				flag = false;
			}
		}

		for (int i = 0; i < numberOfTargetMuscles; i++) {
			exercise = JOptionPane.showInputDialog("Enter exercise type number " + (i + 1) + " name (Upper/Lower..)");
			if (exercise == null) {
				// User pressed cancel
				JOptionPane.showMessageDialog(null, "Thanks for using our app");
				return;
			}
			exercisesType.add(exercise);
		}
		// Create the main frame for the application

		JFrame frame = new JFrame("Heavy Fitness");
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(1115, 700);
		frame.setLocation(140, 10);

		// Loop to create and add panels for each exercise type

		for (int i = 0; i < exercisesType.size(); i++) {
			ExtendedPanel panel = new ExtendedPanel(exercisesType.get(i));
			panel.setBounds(10 + i * 220, 10, 200, 600);
			panels.add(panel);
			// Create and configure the "Add Exercise" button

			JButton addButton = new JButton("Add Exercise");
			addButton.setBounds(10, 530, 180, 30);
			addButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					JTextField textField = new JTextField("Exercise", 17);
					textField.setBackground(Color.cyan);
					textField.setBounds(10, panel.getComponentCount() * 30, 130, 30);
					textField.setEditable(true);
					panel.add(textField);
					panel.revalidate();
					panel.repaint();

					textField.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent e) {
							panel.setSelectedTextField(textField);
						}
					});
				}
			});
			// Create and configure the "Delete Exercise" button

			JButton deleteButton = new JButton("Delete Exercise");
			deleteButton.setBounds(10, 570, 180, 30);
			deleteButton.addActionListener(new ActionListener() {
				@Override
				// Get the selected text field to delete
				public void actionPerformed(ActionEvent e) {
					JTextField selectedTextField = panel.getSelectedField();
					if (selectedTextField != null) {
						panel.remove(selectedTextField);
						panel.revalidate();
						panel.repaint();
						panel.setSelectedTextField(null); // Reset the selected text field
					} else {
						JOptionPane.showMessageDialog(frame, "No Exercise selected!");
					}
				}
			});
			panel.add(addButton);
			panel.add(deleteButton);
			frame.add(panel);
		}

		frame.setVisible(true);
	}
}
