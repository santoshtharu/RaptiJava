// Menu, Menu Item, ToolTipText
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class MenuExample{
	public MenuExample(){
		JFrame frame = new JFrame("Menu Example");
		JMenuBar menuBar = new JMenuBar();
		JMenu fileMenu = new JMenu("File");
		JMenu editMenu = new JMenu("Edit");
		JMenu optionMenu = new JMenu("Option");
		
		JMenuItem newMenuItem = new JMenuItem("New");
		JMenuItem openMenuItem = new JMenuItem("Open");
		JSeparator separator = new JSeparator();
		JMenuItem saveMenuItem = new JMenuItem("Save");
		fileMenu.add(newMenuItem); fileMenu.add(openMenuItem); 
		fileMenu.add(separator); fileMenu.add(saveMenuItem);
		// add layout, font, background under Edit Menu
		menuBar.add(fileMenu); menuBar.add(editMenu); menuBar.add(optionMenu);
		frame.setJMenuBar(menuBar);
		saveMenuItem.setToolTipText("Save your file at desired location.");
		openMenuItem.setToolTipText("Open note file here.");
		
		JTextArea body = new JTextArea(200,150);
			
		frame.add(new JScrollPane(body));
		
		frame.setSize(400,300);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public static void main(String args[]){
		new MenuExample();
	}
}



