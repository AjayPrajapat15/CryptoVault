package com.univ.controller;

import java.util.Properties;


import javax.mail.*;
import javax.mail.PasswordAuthentication;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailSender {

	public MailSender() {
		// TODO Auto-generated constructor stub
	}
	
	public void sendMail(String to,String cc,String bcc,String sub,String content) 
	{

		

		final String myID = "ap6226841@gmail.com";
		final String myPass = "mfru jnur rxad iolx";
		
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.starttls.required", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		props.put("mail.smtp.ssl.protocols", "TLSv1.2"); // ✅ ADD THIS LINE
		props.put("mail.debug", "true");
		
		Session session = Session.getInstance(props, 
		new javax.mail.Authenticator() 
		{
			protected PasswordAuthentication getPasswordAuthentication(){
				return new PasswordAuthentication(myID,myPass);
			}
		}
				);
		
		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(myID));
			message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(to));
			message.setRecipients(Message.RecipientType.CC,InternetAddress.parse(cc));
			message.setRecipients(Message.RecipientType.BCC,InternetAddress.parse(bcc));
			message.setSubject(sub);
			message.setText("Test Mail........!\n\n"+content);
			
			Transport.send(message);
			System.out.println("Mail Sent Succesfully");
		}
		catch(MessagingException e) {
			System.out.println("Error in sending otp: "+e.getMessage());
			
		}
		
	}
}