// FlowLayout Example

// swing
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class FlowLayoutExample1 extends JFrame{
	public FlowLayoutExample1(){
		JPanel panel = new JPanel(); // container
		JButton red = new JButton("RED"); // component
		JButton green = new JButton("GREEN"); // component
		JButton reset = new JButton("RESET");
		JLabel message = new JLabel("Change Color"); // component
		panel.add(red); panel.add(green); panel.add(reset); panel.add(message);
		
		panel.setLayout(new FlowLayout(FlowLayout.LEFT));
		add(panel);
		setSize(500,400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		reset.addActionListener(e->{
			panel.setBackground(null);
			message.setText("Default color of panel.");
		});
		
		red.addActionListener(e->{
			panel.setBackground(Color.RED);
			message.setText("This is RED Color.");
		});
		green.addActionListener(e->{
			panel.setBackground(Color.GREEN);
			message.setText("This is GREEN Color.");
		});
	}
	
	public static void main(String args[]){
		new FlowLayoutExample1();
	}
}


