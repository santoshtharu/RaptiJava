// mouse event
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MouseEventExample extends JFrame implements MouseListener{
	JLabel lbl;
	public MouseEventExample(){
		JPanel panel = new JPanel();
		JButton btn = new JButton("Do Mouse Action on Me");
		lbl = new JLabel("Show Mouse effect on Me");
		panel.add(btn); panel.add(lbl);
		add(panel);
		
		setSize(400,300);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		btn.addMouseListener(this);
	}
	// overriding 5 mouse listener methods
	public void mouseClicked(MouseEvent e){
		lbl.setText("Mouse Clicked by User.");
	}
	public void mouseEntered(MouseEvent e){
		lbl.setForeground(Color.red);
	}
	public void mouseExited(MouseEvent e){
		lbl.setForeground(Color.green);
	}
	public void mousePressed(MouseEvent e){
		lbl.setText("Mouse pressed. Please Release.");
	}
	public void mouseReleased(MouseEvent e){
		lbl.setText("Mouse Released. Do you want to press again?");
	}
	
	public static void main(String args[]){
		new MouseEventExample();
	}
}

