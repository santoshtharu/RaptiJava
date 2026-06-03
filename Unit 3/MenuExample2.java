// MenuItem , Radiobutton checkbox
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MenuExample2{
	public MenuExample2(){
		// frame desing
		JFrame frame = new JFrame("JRadioButtonMenuItem, JCheckBoxMenuItem");
		JMenuBar menuBar = new JMenuBar();
		JMenu radioMenu = new JMenu("RadioButton");
		JMenu checkBoxMenu = new JMenu("CheckBox");
		menuBar.add(radioMenu); menuBar.add(checkBoxMenu);
		frame.setJMenuBar(menuBar);
		JRadioButtonMenuItem beRadio = new JRadioButtonMenuItem("BE");
		JRadioButtonMenuItem bcaRadio = new JRadioButtonMenuItem("BCA");
		ButtonGroup btnGroup = new ButtonGroup();
		btnGroup.add(beRadio); btnGroup.add(bcaRadio);
		radioMenu.add(beRadio); radioMenu.add(bcaRadio);
		// JCheckBoxMenuItem (JAVA, PYTHON, C, C++)
		
		
		frame.setLocationRelativeTo(null);
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public static void main(String args[]){
		new MenuExample2();
	}
}
