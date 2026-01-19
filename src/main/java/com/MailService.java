package com;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService { 	
	@Autowired
	private JavaMailSender mailSender;

	public String sendmail( EntityMail m) {
		SimpleMailMessage msg= new SimpleMailMessage();
		msg.setFrom("nirmal28397@gmail.com");
		msg.setTo(m.getReceiver());
		msg.setSubject(m.getSubject());
		msg.setText(m.getMessage());
		mailSender.send(msg);
		return "Mail Sent Success";
	}
}
