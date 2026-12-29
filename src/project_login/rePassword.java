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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;

public class rePassword extends JFrame{
	boolean ifClicked = true;
	int cansee = 1;
	boolean s1,s2 = false;
	String m,i,p,gomake;
	
	public rePassword(String id, String email,int haveindex) {
		i = id;
		m = email;
		setTitle("비빌번호 재설정");
		Container c = getContentPane();
		c.setLayout(null);
		JLabel PW = new JLabel("NEW PW : ");
		JLabel PWcheck = new JLabel("Check PW : ");
		JPasswordField pw = new JPasswordField();
		JPasswordField pwcheck = new JPasswordField();
		JLabel condition = new JLabel();	//비밀번호 
		JLabel condition2 = new JLabel();	//비밀번호 체크
		JLabel condition3 = new JLabel();	//인증번호 체크
		JLabel condition4 = new JLabel();	//가입 되는지 체크
		JLabel condition5 = new JLabel();
		JLabel eyes1 = new JLabel();
		JButton make = new JButton("확인");
		eyes1.setBounds(350,75,20,20);
		ImageIcon eye1 = new ImageIcon(img("C:\\Users\\USER\\Downloads\\crossed-eye.png",eyes1));
		ImageIcon eyeclose1 = new ImageIcon(img("C:\\Users\\USER\\Downloads\\eye.png",eyes1));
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
		eyes2.setBounds(350,125,20,20);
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
		
		make.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(s1&&s2) {
					for(int i = 0; i < loginmain.alldata.size(); ++i) {
						System.out.println("remove 전 : "+loginmain.alldata.get(i));
					}
					loginmain.alldata.remove(haveindex);
					
					for(int i = 0; i < loginmain.alldata.size(); ++i) {
						System.out.println("remove 후 : "+loginmain.alldata.get(i));
					}
					condition4.setText(null);
					gomake = i+"/"+p+"/"+m;
					loginmain.alldata.add(gomake);
					SaveFile s = new SaveFile();
					s.SaveFile(loginmain.alldata); //repair
					dispose();
				}
				else {
					condition4.setForeground(Color.RED);
					condition4.setText("위 항목을 모두 완료해주세요.");
				}
			}
		});
		
		PW.setBounds(20,60,100,50);
		pw.setBounds(110,70,230,30);
		PWcheck.setBounds(10,110,100,50);
		pwcheck.setBounds(110,120,230,30);
		condition.setBounds(110,95,230,30);
		condition2.setBounds(110,145,230,30);
		condition3.setBounds(110,270,230,30);
		condition4.setBounds(160,480,230,30);
		condition5.setBounds(347,15,90,30);
		make.setBounds(395,203,70,40);
		
		PW.setFont(PW.getFont().deriveFont(15.0f));
		PWcheck.setFont(PWcheck.getFont().deriveFont(15.0f));

		c.add(PW);
		c.add(pw);
		c.add(PWcheck);
		c.add(pwcheck);
		c.add(eyes1);
		c.add(eyes2);
		c.add(condition);
		c.add(condition2);
		c.add(condition3);
		c.add(condition4);
		c.add(condition5);
		c.add(make);
		eyes1.setIcon(eye1);
		eyes2.setIcon(eye2);
		
		setSize(480,280);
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
