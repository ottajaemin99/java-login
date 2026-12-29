package project_login;

import java.awt.Color;
import java.awt.Container;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;	
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class loginmain extends JFrame{
	boolean ifClicked = true;
	int cansee = 1;
	static boolean go = false;
	static ArrayList<String> alldata = new ArrayList<String>();
	
	public loginmain() {
		LoadFile l = new LoadFile();
		l.LoadFile(alldata);
		setTitle("로그인");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(null);
		//배치할것들
		JLabel ID = new JLabel("ID : ");
		JLabel PW = new JLabel("PW : ");
		JLabel Findid = new JLabel("ID찾기");
		JLabel Changepw = new JLabel("비밀번호 변경");
		JLabel makeac = new JLabel("회원가입");
		JLabel slash1 = new JLabel("/");
		JLabel slash2 = new JLabel("/");
		JLabel condition1 = new JLabel();
		JTextField IDT = new JTextField();
		JButton login = new JButton("로그인");
		JPasswordField PWT = new JPasswordField();
		JLabel eyes = new JLabel();
		eyes.setBounds(413,120,20,20);
		ImageIcon eye = new ImageIcon(img("C:\\Users\\USER\\Downloads\\crossed-eye.png",eyes));
		ImageIcon eyeclose = new ImageIcon(img("C:\\Users\\USER\\Downloads\\eye.png",eyes));
		
		//비번 뭐적었는지
		eyes.addMouseListener(new MouseListener() {
			public void mouseClicked(MouseEvent e) {
			}
			public void mousePressed(MouseEvent e) {
				if (ifClicked) {
                   	eyes.setIcon(eyeclose);
                   	PWT.setEchoChar((char) 0);
                } else {
                    eyes.setIcon(eye);
                    PWT.setEchoChar('•');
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
		//아이디 찾기
		Findid.addMouseListener(new MouseListener() {
			public void mouseClicked(MouseEvent e) {
				ID id = new ID();
			}
			public void mousePressed(MouseEvent e) {
			}
			public void mouseReleased(MouseEvent e) {
			}
			public void mouseEntered(MouseEvent e) {
			}
			public void mouseExited(MouseEvent e) {
			}
		});
		//비번 변경
		Changepw.addMouseListener(new MouseListener() {
			public void mouseClicked(MouseEvent e) {
				Password pw = new Password();
			}
			public void mousePressed(MouseEvent e) {
			}
			public void mouseReleased(MouseEvent e) {
			}
			public void mouseEntered(MouseEvent e) {
			}
			public void mouseExited(MouseEvent e) {
			}
		});
		//회원가입
		makeac.addMouseListener(new MouseListener() {
			public void mouseClicked(MouseEvent e) {
				makeaccount ac = new makeaccount();
			}
			public void mousePressed(MouseEvent e) {
			}
			public void mouseReleased(MouseEvent e) {
			}
			public void mouseEntered(MouseEvent e) {
			}
			public void mouseExited(MouseEvent e) {
			}
		});
		
		login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MD5 MD = new MD5();
				String id = IDT.getText();
				String pwp = new String(PWT.getPassword());
				String Password = MD.makeMD5(pwp);
				String log = id+"/"+Password;
				for(int i=0;i<alldata.size();++i) {
					if(alldata.get(i).contains(log)) {
						Login l = new Login();
						condition1.setText(null);
						break;
					}
					else {
						condition1.setText("로그인 실패");
						condition1.setForeground(Color.RED);
					}
				}
			}
		});
		
		//배치
		ID.setBounds(70, 50, 50, 50);
		IDT.setBounds(110,64,300,30);
		PW.setBounds(56, 100, 60, 50);
		PWT.setBounds(110,114,300,30);
		Findid.setBounds(215,200,50,50);
		slash1.setBounds(252,200,50,50);
		Changepw.setBounds(260,200,100,50);
		slash2.setBounds(337,200,50,50);
		makeac.setBounds(346,200,50,50);
		login.setBounds(476,80,80,50);
		condition1.setBounds(476,90,100,100);
		
		//폰트
		ID.setFont(ID.getFont().deriveFont(20.f));
		PW.setFont(PW.getFont().deriveFont(20.f));
		slash1.setFont(slash1.getFont().deriveFont(15.0f));
		slash2.setFont(slash2.getFont().deriveFont(15.0f));
		
		//추가
		c.add(ID);
		c.add(PW);
		c.add(Findid);
		c.add(Changepw);
		c.add(makeac);
		c.add(slash1);
		c.add(slash2);
		c.add(login);
		c.add(IDT);
		c.add(PWT);
		c.add(eyes);
		c.add(condition1);
		eyes.setIcon(eye);
		
		setSize(650,300);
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
	
	public static void main(String[] args) {
		loginmain main  = new loginmain();
		Mail m = new Mail();

	}

}
