// shortcut key with menu, menuitem
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

class ShortcutKeyExample extends JFrame{
	public ShortcutKeyExample(){
		JPanel panel = new JPanel();
		JMenuBar menuBar = new JMenuBar();
		JMenu colorMenu = new JMenu("Color");
		JMenuItem redMenuItem = new JMenuItem("Red");
		JMenuItem resetMenu = new JMenuItem("Reset");
		colorMenu.add(redMenuItem); colorMenu.add(resetMenu);
		menuBar.add(colorMenu);
		setJMenuBar(menuBar);
		add(panel);
		setSize(400,300);
		setTitle("Shortcut key with menu, menuitem");
		setVisible(true);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		// alt key
		colorMenu.setMnemonic(KeyEvent.VK_C);
		redMenuItem.setMnemonic(KeyEvent.VK_R);
		redMenuItem.addActionListener(e->panel.setBackground(Color.red));
		// ctrl key= reset = ctrl+s
		resetMenu.setAccelerator(
			KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK)
		);
		resetMenu.addActionListener(e->panel.setBackground(null));
		
	}
	public static void main(String args[]){
		new ShortcutKeyExample();
	}
}
