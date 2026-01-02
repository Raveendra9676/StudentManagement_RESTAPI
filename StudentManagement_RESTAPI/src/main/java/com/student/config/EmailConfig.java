package com.student.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
public class EmailConfig {
	
	@Autowired
	JavaMailSender javaMailSender;
	@Value("${spring.mail.username}")
	private  String from;
	
	public void send(String to,String name)
	{
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom(from);
		message.setTo(to);
		message.setSubject("Registration Successful");
		message.setText("Welcome! Registration successful");
		javaMailSender.send(message);
		
	}

}
