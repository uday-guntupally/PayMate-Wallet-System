package p1;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.*;

public class Sendotp{

	public static int sendOTP(String to) {
        	Scanner scanner = new Scanner(System.in);

        	String from = "ronyudayrony@gmail.com";
        	String password = "tswbzvnyrinohsjw";

        	Random rand = new Random();
        	int otp = rand.nextInt(9000) + 1000;

        	// to send the email
        	boolean sent = sendEmail(from, password, to, otp);
        	if (sent) {
            		System.out.println("OTP sent to mail successfully!");
        	} else {
            		System.out.println("Failed to send OTP email.");
        	}
		return otp;
    	}

	public static boolean sendEmail(String from, String password, String to, int otp) {
        	// SMTP server configuration for Gmail
        	Properties props = new Properties();
        	props.put("mail.smtp.host", "smtp.gmail.com");
        	props.put("mail.smtp.port", "587");
        	props.put("mail.smtp.auth", "true");
        	props.put("mail.smtp.starttls.enable", "true");

        	
        	Session session = Session.getInstance(props, new Authenticator() {
            	protected PasswordAuthentication getPasswordAuthentication() {
                	return new PasswordAuthentication(from, password);
            	}
        	});

        	try {
            	// Compose the email
            		Message message = new MimeMessage(session);
            		message.setFrom(new InternetAddress(from));
            		message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            			message.setSubject("OTP for Paymate Login");
            			message.setText("Please Don't Share this password to anyone. "+ otp + " is the otp for login.");

            			//to Send the email
            			Transport.send(message);
            			return true;
        	} catch (MessagingException e) {
            		e.printStackTrace();
            		return false;
        	}
    	}
}
