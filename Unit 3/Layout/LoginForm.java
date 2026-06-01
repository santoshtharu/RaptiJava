// GridLayout
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LoginForm{
	public LoginForm(){
		JFrame frame = new JFrame("Login Form!");
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(5,1));
		frame.add(panel);
		JLabel userLabel = new JLabel("Enter Your Username:");
		JTextField username = new JTextField(50);
		username.setFont(new Font("Arial", Font.BOLD, 40)); // font set
		JLabel passwordLabel = new JLabel("Enter your password!");
		JPasswordField password = new JPasswordField(50);
		JButton login = new JButton("Login");
		
		panel.add(userLabel); panel.add(username);
		panel.add(passwordLabel); panel.add(password); panel.add(login);
		frame.setSize(400,500);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		// login action
		login.addActionListener(
			e->{
				String uname = username.getText();
				String pass = String.valueOf(password.getPassword()); //outdated 
				JOptionPane.showMessageDialog(null, "Username: "+ uname+"Password "
				+ pass);
			}
		);
		
	}
	
	public static void main(String args[]){
		new LoginForm();
	}
}
