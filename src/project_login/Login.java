package project_login;

import java.awt.Container;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Login extends JFrame{
	public Login() {
		setTitle("로그인 성공");
		Container c = getContentPane();
		c.setLayout(null);
		JLabel login = new JLabel("로그인 성공!");
		
		login.setBounds(150,60,200,100);
		login.setFont(login.getFont().deriveFont(20.0f));
		c.add(login);
		
		setSize(480,280);
		setVisible(true);
	}
}
