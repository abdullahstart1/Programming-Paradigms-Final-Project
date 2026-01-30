package eventDriven;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ExtendedPanel extends JPanel {
	private JTextField selectedTextField; // Holds the currently selected text field
	private JLabel label; // Label to display the title of the panel
	private JTextField text; // Text field to display "Days"
	
	public ExtendedPanel(String title) {		// Initialize and add the label with the given title
		this.selectedTextField = null;
		label = new JLabel(title);
		label.setBounds(10, 10, 180, 30);
		this.setBackground(Color.magenta);
		this.add(label);
		text = new JTextField("Days", 15); 		// Initialize and add the text field with the default text "Days"
		text.setBounds(10, 50, 180, 30);
		this.add(text);
		this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
	}

	public void setSelectedTextField(JTextField selecedField) {
		this.selectedTextField = selecedField;
	}

	public JTextField getSelectedField() {
		return this.selectedTextField;
	}

}
