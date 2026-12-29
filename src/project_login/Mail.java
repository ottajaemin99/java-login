package project_login;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.*;

public class Mail {
	    // 메일 정보 설정
	    private final String FROM = "jaemin091018@naver.com"; // 보내는 사람 이메일
	    private final String FROMNAME = "로그인"; // 보내는 사람 이름
	    private final String SMTP_USERNAME = "jaemin091018@naver.com"; // SMTP 사용자 이메일
	    private final String SMTP_PASSWORD = "7T7SV82Z4769"; // SMTP 비밀번호
	    private final String HOST = "smtp.naver.com"; // SMTP 서버 주소
	    private final int PORT = 587; // 포트
	    private final String SUBJECT = "인증번호"; // 메일 제목
	    Random r = new Random();
	    int sent = r.nextInt(9000)+1000;

	    public int sendMail(String TO) {
	        if (TO == null || TO.trim().isEmpty()) {
	            throw new IllegalArgumentException("받는 사람 이메일 주소가 비어 있습니다.");
	        }

	        final String BODY = String.join("",
	        	    "<h1 style='color:#4CAF50;'>인증 메일</h1>",
	        	    "<p>인증번호는 <strong>" + sent + "</strong> 입니다.</p>"
	        	);

	        try {
	            Properties props = new Properties();
	            props.put("mail.transport.protocol", "smtp");
	            props.put("mail.smtp.port", PORT);
	            props.put("mail.smtp.starttls.enable", "true");
	            props.put("mail.smtp.auth", "true");

	            Session session = Session.getInstance(props);
	            MimeMessage msg = new MimeMessage(session);
	            msg.setFrom(new InternetAddress(FROM, FROMNAME));
	            msg.setRecipient(Message.RecipientType.TO, new InternetAddress(TO));
	            msg.setSubject(SUBJECT);
	            msg.setContent(BODY, "text/html; charset=UTF-8");

	            Transport transport = session.getTransport();
	            try {
	                transport.connect(HOST, SMTP_USERNAME, SMTP_PASSWORD);
	                transport.sendMessage(msg, msg.getAllRecipients());
	                System.out.println("발송됨");
	                System.out.println(sent);
	                loginmain.go = true;
	            } catch (Exception ex) {
	                ex.printStackTrace();
	                System.out.println("메일 전송 실패: " + ex.getMessage());
	                loginmain.go = false;
	            } finally {
	                transport.close();
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            System.out.println("예외 발생: " + e.getMessage());
	        }
	        
	        return sent;
	    }
}
