// Layout: BorderLayout, GridLayout, FlowLayout
// Agenda: GridBagLayout, GridBagConstrains, 
// GUI Control: Basic GUI controls: JLabel, JTextField,
// JButton, JTextArea, JPasswordField, 
// Selective Controls: JRadioButton, JCheckBox, JComboBox, JList

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class StudentForm{
	public static void main(String args[]){
		JFrame frame = new JFrame("GridBagLayout : GUI Controls");
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5,5,5,5); // margin: top, left, buttom, right
		gbc.fill = GridBagConstraints.HORIZONTAL; 
		// GUI controls 
		JLabel nameLabel = new JLabel("Name");
		JTextField nameField = new JTextField(20);
		JLabel genderLabel = new JLabel("Gender");
		JRadioButton male = new JRadioButton("Male");
		JRadioButton female = new JRadioButton("Female");
		JRadioButton others = new JRadioButton("Others");
		ButtonGroup btngroup = new ButtonGroup();
		btngroup.add(male); btngroup.add(female); btngroup.add(others);
		JLabel courseLabel = new JLabel("Course");
		JCheckBox java = new JCheckBox("Java");
		JCheckBox python = new JCheckBox("Python");
		JCheckBox cp = new JCheckBox("C++");
		
		// coordination 
		gbc.gridy=0; gbc.gridx=0;
		panel.add(nameLabel, gbc);
		gbc.gridx=1;
		panel.add(nameField, gbc);
		
		gbc.gridy=1; gbc.gridx=0;
		panel.add(genderLabel, gbc);
		JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		genderPanel.add(male); genderPanel.add(female); genderPanel.add(others);
		gbc.gridx=1;
		panel.add(genderPanel, gbc);
		frame.add(panel);
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}

