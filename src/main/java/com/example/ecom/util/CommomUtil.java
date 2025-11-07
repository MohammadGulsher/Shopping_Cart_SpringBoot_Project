package com.example.ecom.util;

import java.io.UnsupportedEncodingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletRequest;

public class CommomUtil {

	@Autowired
	private static JavaMailSender mailSender;
	
	public static Boolean sendMail(String url,String reciepentEmail) throws UnsupportedEncodingException, MessagingException
	{
		MimeMessage message=mailSender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(message);
		
		helper.setFrom("gulsherplusali@gmail.com","Shooping card");
		helper.setTo(reciepentEmail);
		;
		String content="<p>Hello</p>"+url +"<p>Change Password</p>";
		
		helper.setSubject("Password reset");
		helper.setText(content, true);
		mailSender.send(message);
		return true;
	}

	public static String generateUrl(HttpServletRequest request) {
	String siteUrl=request.getRequestURI().toString();
	 return siteUrl.replace(request.getServletPath(),"");
	
	
	}
}
