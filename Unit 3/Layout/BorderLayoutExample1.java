// BorderLayout
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BorderLayoutExample1{
	public BorderLayoutExample1(){
		JFrame frame = new JFrame("This is Border Layout.");
		frame.setSize(400,500);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout());
		
		JButton north = new JButton("NORTH");
		JButton south = new JButton("SOUTH");
		JButton west = new JButton("WEST");
		JButton east = new JButton("EAST");
		JButton center = new JButton("CENTER");
		frame.add(north, BorderLayout.NORTH);
		frame.add(south, BorderLayout.SOUTH);
		frame.add(west, BorderLayout.WEST);
		frame.add(east, BorderLayout.EAST);
		frame.add(center, BorderLayout.CENTER);
		
		frame.setVisible(true);
		frame.setLocationRelativeTo(null); // popup at center
		
		center.addActionListener(
		e->{
			center.setBackground(Color.GREEN);
			center.setForeground(Color.WHITE);
			JOptionPane.showMessageDialog(null, "Color Changed!");
		}
		);
		
		
	
	}
	
	public static void main(String args[]){
		new BorderLayoutExample1();
	}
}