// Menu, Menu Item, ToolTipText
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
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
		body.setFont(new Font("Arial",Font.PLAIN,20));	
		frame.add(new JScrollPane(body));
		
		frame.setSize(400,300);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		saveMenuItem.addActionListener(e->{
			try{
				File file = new File("myfile.txt");
				FileWriter fw = new FileWriter(file);
				fw.write(body.getText());
				fw.close();
				JOptionPane.showMessageDialog(null,"File saved.");
			}
			catch(Exception a){
				JOptionPane.showMessageDialog(null, "Error "+a);
				}
		});
	}
	
	public static void main(String args[]){
		new MenuExample();
	}
}



