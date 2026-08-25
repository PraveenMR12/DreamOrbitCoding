package org.dreamorbit.mail.service;

import java.io.File;
import java.io.IOException;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import lombok.RequiredArgsConstructor;

@Service
public class MessageService {

	@Autowired
	private JavaMailSender mailSender;
	
	public void sendMail(String toEmail, String subject, String body) {
		
		SimpleMailMessage message = new SimpleMailMessage();
		
		message.setFrom("ghost.ps.2010@gmail.com");
		message.setTo(toEmail);
		message.setSubject(subject);
		message.setText(body);
		
		String path="C:\\Users\\praveen.mr\\Pictures\\Screenshots\\Screenshot (1).png";
		File file =new File(path);
		
		
//		message.addAttachment("file", file);		
		mailSender.send(message);
		System.out.println("Message Sent");
	}
	
	
	public void sendMailUsingMemeMailService(String toEmail, String subject, String body) throws MessagingException, IOException {
		
			MimeMessage message = mailSender.createMimeMessage();
			
			MimeMessageHelper helper = new MimeMessageHelper(message, true);
		
			
			helper.setFrom("ghost.ps.2010@gmail.com");
			helper.setTo(toEmail);
			helper.setSubject(subject);
		
			
			MimeMultipart mimeMultipart = new MimeMultipart();
			
			
			MimeBodyPart textMime = new MimeBodyPart();
			textMime.setText(body);
			mimeMultipart.addBodyPart(textMime);
			
			
			MimeBodyPart fileMime = new MimeBodyPart();
			String path="C:\\Users\\praveen.mr\\Pictures\\Screenshots\\Screenshot (1).png";
			File file=new File(path);
			fileMime.attachFile(file);
			mimeMultipart.addBodyPart(fileMime);
			
			
			message.setContent(mimeMultipart);
			
			mailSender.send(message);
		
			System.out.println("Sent success....");
	
	}
}
