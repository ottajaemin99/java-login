package project_login;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Password extends JFrame{
	String email[] = {"naver.com", "gmail.com", "daum.net"};
	int cer;
	int sec = 180;
	boolean check = false;
	
	public Password() {
		setTitle("비밀번호 변경");
		Container c = getContentPane();
		c.setLayout(null);
		JLabel Email = new JLabel("Email : ");
		JLabel aa = new JLabel("@");
		JTextField Em = new JTextField();
		JLabel che = new JLabel("인증번호 : ");
		JTextField cheb = new JTextField();	//인증번호 입력
		JButton end = new JButton("확인");
		JButton yn = new JButton("인증");
		JButton send = new JButton("발송");
		JComboBox semail = new JComboBox(email);
		JLabel condition1 = new JLabel();
		JLabel condition2 = new JLabel();
		JLabel time = new JLabel();	//시간
		
		Email.setBounds(40,50,100,50);
		Em.setBounds(110,60,150,30);
		che.setBounds(10, 100, 100, 50);
		cheb.setBounds(110, 110, 150, 30);
		end.setBounds(383,203,70,40);
		condition2.setBounds(220,200,2000,40);
		semail.setBounds(280,60,100,30);
		aa.setBounds(262, 48,50,50);
		yn.setBounds(280,110,80,30);
		send.setBounds(380,60,70,30);
		time.setBounds(388,50,100,100);
		condition1.setBounds(110,100,100,100);
		
		
		yn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a = Integer.parseInt(cheb.getText());
				if(cer == a) {
					if(cer == 99999) {
						condition1.setForeground(Color.RED);
						condition1.setText("인증실패");
						check = false;
					}
					else {
						condition1.setForeground(Color.GREEN);
						condition1.setText("인증완료");
						sec = -1;
						check = true;
					}
					
				}
				else {
					condition1.setForeground(Color.RED);
					condition1.setText("인증실패");
					check = false;
				}
				
			}
		});
		send.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Mail m = new Mail();
				cer = m.sendMail(Em.getText()+"@"+semail.getSelectedItem());
				//System.out.println(cer);
				
				Timer t = new Timer();
				
				TimerTask timertask = new TimerTask() {
					@Override
					public void run() {
						int min = sec / 60;
			            int second = sec % 60;
			            time.setText( String.format("%02d:%02d", min, second));
						sec--;
						
						if(sec<0) {
							cer = 99999;
							sec = 180;
							time.setText("재발송");
							t.cancel();
						}
					}
				};
				
				if(loginmain.go) {
					t.schedule(timertask, 0, 1000);
				}
				else {
					time.setText("email입력");
					cer = 99999;
				}
			}
		});
		end.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String email = Em.getText()+"@"+semail.getSelectedItem();;
				System.out.println("입력 email : "+ email);
				String[] infor = new String[3];
				int haveindex = 0;
				boolean is = false;
				for(int i=0; i<loginmain.alldata.size();i++) {	//어느 위치에 그 정보가 있는지 확인
					if(!email.isEmpty() && loginmain.alldata.get(i).contains(email)) {
						haveindex = i;
						is = true;
					}
				}
				if(is&&check) {	//email이 있다면
					infor = loginmain.alldata.get(haveindex).split("/");
					rePassword re = new rePassword(infor[0],infor[2],haveindex);
					condition2.setText(null);
				}
				else {	//email이 없다면
					condition2.setText("회원가입이 안된 계정입니다.");
					condition2.setForeground(Color.RED);
				}
			}
		});
		
		Email.setFont(Email.getFont().deriveFont(20.0f));
		che.setFont(che.getFont().deriveFont(20.0f));
		aa.setFont(che.getFont().deriveFont(15.0f));
		
		c.add(Email);
		c.add(Em);
		c.add(che);
		c.add(end);
		c.add(cheb);
		c.add(semail);
		c.add(aa);
		c.add(yn);
		c.add(send);
		c.add(condition1);
		c.add(time);
		c.add(condition2);
		
		setSize(470,280);
		setVisible(true);
	}
}
