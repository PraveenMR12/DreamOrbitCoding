package org.dreamorbit.mail;

import java.util.Random;

import org.dreamorbit.mail.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import jakarta.mail.MessagingException;


@SpringBootApplication
public class JavaMailApplication {
	
	@Autowired
	private MessageService messageService;

	public static void main(String[] args) {
		SpringApplication.run(JavaMailApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void sendMail() {
		int otp = new Random().nextInt(999999);
		try {
			messageService.sendMailUsingMemeMailService("praveenghost12@gmail.com", "Do not reply", String.format("Otp for the verification: %06d", otp));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
