package project_login;

import java.awt.Color;
import java.awt.Container;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class findID extends JFrame{
	public findID(String email,int haveindex) {
		setTitle("아이디 확인");
		Container c = getContentPane();
		c.setLayout(null);
		JLabel find = new JLabel();
		
		find.setBounds(50,60,1000,100);
		find.setFont(find.getFont().deriveFont(20.0f));

		String alld = loginmain.alldata.get(haveindex);
		String[] spliltall = alld.split("/");
		if(email.equals(spliltall[2])) {
			find.setText("ID: "+spliltall[0]);
		}
		
		c.add(find);
		
		setSize(480,280);
		setVisible(true);
	}
}
