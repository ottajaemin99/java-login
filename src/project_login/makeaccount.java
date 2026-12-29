package project_login;

import java.awt.Color;
import java.awt.Container;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.util.*;

public class makeaccount extends JFrame{
	boolean ifClicked = true;
	int cansee = 1;
	String email[] = {"naver.com", "gmail.com", "daum.net"};
	int cer;
	boolean s1,s2,s3,s4,s5 = false;	// s1 = 첫 비번, s2 =  비번 일치?, s3 = 인증번호 일치?; s4 = ID유무, s5 = 중복
	int sec = 180;
	String m,i,p,gomake;
	
	public makeaccount() {
		setTitle("ID찾기");
		Container c = getContentPane();
		c.setLayout(null);
		JLabel ID = new JLabel("ID : ");
		JTextField id = new JTextField();//아이디 입력
		JLabel PW = new JLabel("PW : ");
		JLabel PWcheck = new JLabel("Check PW : ");
		JButton is = new JButton("중복 확인");
		JLabel Email = new JLabel("Email : ");
		JLabel aa = new JLabel("@");
		JButton send = new JButton("발송");
		JLabel time = new JLabel();	//시간
		JTextField Em = new JTextField();	//email 입력
		JLabel che = new JLabel("인증번호 : ");
		JTextField cheb = new JTextField();//인증번호 입력
		JButton yn = new JButton("인증");
		JButton end = new JButton("확인");
		JComboBox semail = new JComboBox(email);
		JButton make = new JButton("가입");
		JButton can = new JButton("취소");
		JLabel condition = new JLabel();	//비밀번호 
		JLabel condition2 = new JLabel();	//비밀번호 체크
		JLabel condition3 = new JLabel();	//인증번호 체크
		JLabel condition4 = new JLabel();	//가입 되는지 체크
		JLabel condition5 = new JLabel();
		JPasswordField pw = new JPasswordField();
		JPasswordField pwcheck = new JPasswordField();
		JLabel eyes1 = new JLabel();
		eyes1.setBounds(350,125,20,20);
		ImageIcon eye1 = new ImageIcon(img("C:\\Users\\USER\\Downloads\\crossed-eye.png",eyes1));
		ImageIcon eyeclose1 = new ImageIcon(img("C:\\Users\\USER\\Downloads\\eye.png",eyes1));

		//마우스 리스너
		eyes1.addMouseListener(new MouseListener() {
			public void mouseClicked(MouseEvent e) {
			}
			public void mousePressed(MouseEvent e) {
				if (ifClicked) {
                   	eyes1.setIcon(eyeclose1);
                   	pw.setEchoChar((char) 0);
                } else {
                    eyes1.setIcon(eye1);
                    pw.setEchoChar('•');
                }
				ifClicked = !ifClicked;
			}
			public void mouseReleased(MouseEvent e) {
			}
			public void mouseEntered(MouseEvent e) {
			}
			public void mouseExited(MouseEvent e) {
			}
		});
		JLabel eyes2 = new JLabel();
		eyes2.setBounds(350,175,20,20);
		ImageIcon eye2 = new ImageIcon(img("C:\\Users\\USER\\Downloads\\crossed-eye.png",eyes2));
		ImageIcon eyeclose2 = new ImageIcon(img("C:\\Users\\USER\\Downloads\\eye.png",eyes2));

		//마우스 리스너
		eyes2.addMouseListener(new MouseListener() {
			public void mouseClicked(MouseEvent e) {
			}
			public void mousePressed(MouseEvent e) {
				if (ifClicked) {
                   	eyes2.setIcon(eyeclose2);
                   	pwcheck.setEchoChar((char) 0);
                } else {
                    eyes2.setIcon(eye2);
                    pwcheck.setEchoChar('•');
                }
				ifClicked = !ifClicked;
			}
			public void mouseReleased(MouseEvent e) {
			}
			public void mouseEntered(MouseEvent e) {
			}
			public void mouseExited(MouseEvent e) {
			}
		});
		pw.addKeyListener(new KeyListener() {
		    public void keyPressed(KeyEvent e) {
		        // 키를 눌렀을 때
		    }
		    public void keyReleased(KeyEvent e) {
		    	String text = new String(pw.getPassword());
		        if(text.length()<8) {
		        	condition.setForeground(Color.RED);
		        	condition.setText("8자 이상 입력해주세요");
		        	s1 = false;
		        }
		        else {
		        	boolean hasSpecial = text.matches(".*[^a-zA-Z0-9가-힣ㄱ-ㅎㅏ-ㅣ].*");
		        	boolean containsNumber = text.matches(".*\\d.*"); 
		        	boolean containsEnglish1 = text.matches(".*[a-zA-Z].*");

		        	if(hasSpecial==false) {
		        		condition.setForeground(Color.RED);
		        		condition.setText("특수 문자를 1개 이상 사용해주세요");
		        		s1 = false;
		        	}
		        	else {
		        		if(containsNumber==false) {
		        			condition.setForeground(Color.RED); 
		        			condition.setText("숫자를 1개 이상 사용해주세요");
		        			s1 = false;
		        		}
		        		else {
		        			if(containsEnglish1 == false) {
		        				condition.setForeground(Color.RED);
		        				condition.setText("영어를 입력해주세요");
		        				s1 = false;
		        			}
		        			else {
		        				condition.setForeground(Color.GREEN);
		        				condition.setText("사용할 수 있습니다.");
		        				s1 = true;
		        			}
		        		}
		        	}
		        }
		        String pwch = new String(pwcheck.getPassword());
		    	   String pwp = new String(pw.getPassword());
		    	if(pwch.equals(pwp)) {
		    		condition2.setForeground(Color.GREEN);
		    		condition2.setText("일치합니다.");
		    		s2 = true;
		    	}
		    	else {
		    		condition2.setForeground(Color.RED);
		    		condition2.setText("일치하지 않습니다.");
		    		s2 = false;
		    	}
		    }
		    public void keyTyped(KeyEvent e) {
		        
		    }

		});
		pwcheck.addKeyListener(new KeyListener() {
		    public void keyPressed(KeyEvent e) {
		        // 키를 눌렀을 때
		    }
		    public void keyReleased(KeyEvent e) {
		    	 String pwch = new String(pwcheck.getPassword());
		    	 String pwp = new String(pw.getPassword());
		    	if(pwch.equals(pwp)) {
		    		condition2.setForeground(Color.GREEN);
		    		condition2.setText("일치합니다.");
		    		String pwt = new String(pwcheck.getPassword());
		    		MD5 MD = new MD5();
		    		p = MD.makeMD5(pwt);
		    		s2 = true;
		    	}
		    	else {
		    		condition2.setForeground(Color.RED);
		    		condition2.setText("일치하지 않습니다.");
		    		s2 = false;
		    	}
		    }
		    public void keyTyped(KeyEvent e) {
		        
		    }

		});
		
		yn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a = Integer.parseInt(cheb.getText());
				if(cer == a) {
					if(cer == 99999) {
						condition3.setForeground(Color.RED);
						condition3.setText("인증실패");
						s3 = false;
					}
					else {
						condition3.setForeground(Color.GREEN);
						condition3.setText("인증완료");
						sec = -1;
						s3 = true;
					}
					
				}
				else {
					condition3.setForeground(Color.RED);
					condition3.setText("인증실패");
					s3 = false;
				}
				
			}
		});
		
		send.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Mail mail = new Mail();
				cer = mail.sendMail(Em.getText()+"@"+semail.getSelectedItem());
				m =Em.getText()+"@"+semail.getSelectedItem();
				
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
		
		make.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = id.getText().trim();
				if(text.isEmpty()) {
					s4 = false;
				}
				else {
					s4 = true;
				}
				
				if(s1&&s2&&s3&&s4&&s5) {
					condition4.setText(null);
					i = id.getText();
					gomake = i+"/"+p+"/"+m;
					loginmain.alldata.add(gomake);
					SaveFile s = new SaveFile();
					s.SaveFile(loginmain.alldata);
					dispose();
				}
				else {
					condition4.setForeground(Color.RED);
					condition4.setText("위 항목을 모두 완료해주세요.");
				}
			}
		});
		
		can.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		
		is.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String aa = id.getText();
				for(int i=0;i<loginmain.alldata.size();i++) {
					String b = loginmain.alldata.get(i);
					String[] c = b.split("/");
					if(aa.equals(c[0])) {
						s5 = false;
						condition5.setForeground(Color.RED);
						condition5.setText("중복입니다.");
						break;
					}
					else {
						s5 = true;
						condition5.setForeground(Color.GREEN);
						condition5.setText("사용 가능합니다.");
						
					}
				}
			}
		});

		ID.setBounds(70,30,100,50);
		id.setBounds(110,40,230,30);
		PW.setBounds(60,110,100,50);
		pw.setBounds(110,120,230,30);
		PWcheck.setBounds(10,160,100,50);
		pwcheck.setBounds(110,170,230,30);
		Email.setBounds(40,230,100,50);
		Em.setBounds(110,240,150,30);
		semail.setBounds(280,240,100,30);
		aa.setBounds(262,228,50,50);
		is.setBounds(345,40,90,30);
		che.setBounds(20,290,100,50);
		cheb.setBounds(110,300,150,30);
		yn.setBounds(270,300,80,30);
		can.setBounds(395,522,70,40);
		make.setBounds(325,522,70,40);
		condition.setBounds(110,145,230,30);
		condition2.setBounds(110,195,230,30);
		condition3.setBounds(110,320,230,30);
		condition4.setBounds(160,530,230,30);
		condition5.setBounds(347,65,90,30);
		send.setBounds(385,240,60,30);
		time.setBounds(389,266,100,20);
		
		
		ID.setFont(ID.getFont().deriveFont(15.0f));
		PW.setFont(PW.getFont().deriveFont(15.0f));
		PWcheck.setFont(PWcheck.getFont().deriveFont(15.0f));
		Email.setFont(Email.getFont().deriveFont(15.0f));
		che.setFont(che.getFont().deriveFont(15.0f));
		aa.setFont(che.getFont().deriveFont(13.0f));
		is.setFont(is.getFont().deriveFont(13.0f));
		che.setFont(che.getFont().deriveFont(15.0f));
		
		
		c.add(ID);	
		c.add(id);
		c.add(PW);
		c.add(pw);
		c.add(PWcheck);
		c.add(pwcheck);
		c.add(eyes1);
		c.add(eyes2);
		c.add(Email);
		c.add(Em);
		c.add(semail);
		c.add(aa);
		c.add(is);
		c.add(che);
		c.add(cheb);
		c.add(yn);
		c.add(can);
		c.add(make);
		c.add(condition);
		c.add(condition2);
		c.add(condition3);
		c.add(condition4);
		c.add(condition5);
		c.add(send);
		c.add(time);
		eyes1.setIcon(eye1);
		eyes2.setIcon(eye2);
		
		setSize(480,600);
		setVisible(true);
	}
	
	public static Image img(String a, JLabel eyes) {
		BufferedImage img = null;
		try {
		    img = ImageIO.read(new File(a));
		} catch (IOException e) {
		    e.printStackTrace();
		}
		Image dimg = img.getScaledInstance(eyes.getWidth(), eyes.getHeight(),
		        Image.SCALE_SMOOTH);
		
		return dimg;
	}
}
