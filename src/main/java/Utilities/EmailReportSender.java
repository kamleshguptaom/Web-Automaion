package Utilities;

import java.io.File;
import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.BodyPart;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

public class EmailReportSender {

	public static void sendReportByEmail(String className, String path, String reportPath, String fromEmail, String toEmail) {
//		final String fromEmail = "kamlesh.gupta@galentictech.com";
		final String password = "sfdxvcygjnduidnz"; // Use App Password for Gmail

		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com"); // SMTP Host
		props.put("mail.smtp.port", "587"); // TLS Port
		props.put("mail.smtp.auth", "true"); // Enable Authentication
		props.put("mail.smtp.starttls.enable", "true"); // Enable StartTLS

		Session session = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(fromEmail, password);
			}
		});
		// session.setDebug(true);

		//System.out.println(path);

		try {
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(fromEmail, "Automation Reports"));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
//			message.setRecipients(Message.RecipientType.CC, InternetAddress.parse("cc1@example.com"));
//			message.setRecipients(Message.RecipientType.BCC, InternetAddress.parse("bcc1@example.com"));
			message.setSubject("📄 Automation Report - "+ className +" - " + java.time.LocalDateTime.now()
					.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));

			// Email Body
			BodyPart messageBodyPart = new MimeBodyPart();
			messageBodyPart.setText(
					"Hi,\n\nPlease find attached latest automation test report.\n\nRegards,\nAutomation Team");

			// System.out.println("Reached here.......");

			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart);

			// First attachment
			if (path != null) {
				MimeBodyPart attachment1 = new MimeBodyPart();
				attachment1.attachFile(new File(path));
				//attachment1.setFileName("ExecutionLog.xlsx"); // Optional: custom name
				multipart.addBodyPart(attachment1);
			}

			// Second attachment
			if (reportPath != null) {
				MimeBodyPart attachment2 = new MimeBodyPart();
				attachment2.attachFile(new File(reportPath));
				//attachment2.setFileName("ExtentReport.html"); // Optional
				multipart.addBodyPart(attachment2);
			}

			// Set content to message
			message.setContent(multipart);

			Transport.send(message);
			System.out.println("\n✅ Reports Sent Successfully on Email to " + toEmail);

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("❌ Failed to send email: " + e.getMessage());
		}
	}

	public static void main(String args[]) {
		sendReportByEmail(null, null, null, "kamlesh.gupta@galentictech.com", "kamlesh.gupta@galentictech.com");
	}
}
