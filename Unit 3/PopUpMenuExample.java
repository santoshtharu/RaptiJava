// POPUP MENU
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

class PopUpMenuExample extends JFrame{
	public PopUpMenuExample(){
		JPanel panel = new JPanel();
		JPopupMenu popup = new JPopupMenu();
		JMenuItem redMenu = new JMenuItem("Red");
		JMenuItem greenMenu = new JMenuItem("Green");
		JSeparator separator = new JSeparator();
		JMenuItem resetMenu = new JMenuItem("Reset");
		popup.add(redMenu); popup.add(greenMenu);
		popup.add(separator); popup.add(resetMenu);
		// setting popup Menu into panel
		panel.setComponentPopupMenu(popup);
		add(panel);
		setTitle("Popup Menu Example");
		setSize(400,300);
		setVisible(true);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		redMenu.addActionListener(e->panel.setBackground(Color.red));
		greenMenu.addActionListener(e->panel.setBackground(Color.green));
		resetMenu.addActionListener(e->panel.setBackground(null));
	}
	public static void main(String args[]){
		new PopUpMenuExample();
	}
}