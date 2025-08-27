package Services;

import Models.MailBodyRequest;
import Models.PasswordMailBodyRequest;
import Models.QuotationMailBodyRequest;
import Models.ReportMailBodyRequest;
import Models.VerificationMailBodyRequest;
import Utils.HttpResponse;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class EmailService {
    public static final String MAIL_SEND_WITH_SUCCESS = "Mail Send With Success";
    public static final String CANNOT_SEND_MAIL = "Cannot Send Mail";
    @Autowired
    private JavaMailSender javaMailSender;
    @Autowired
    private TemplateEngine templateEngine;


    public HttpResponse sendEmail(PasswordMailBodyRequest mailBodyRequest) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        Context context = new Context();
        context.setVariable("username", mailBodyRequest.getLastName() + " " + mailBodyRequest.getFirstName());
        context.setVariable("password", mailBodyRequest.getPassword());

        String html = templateEngine.process("password-template", context);

        helper.setTo(mailBodyRequest.getMailTo());
        helper.setSubject(mailBodyRequest.getSubject());
        helper.setText(html, true);

        try {
            javaMailSender.send(mimeMessage);
            return new HttpResponse(MAIL_SEND_WITH_SUCCESS, HttpStatus.OK);
        }catch (Exception e){
            return new HttpResponse(CANNOT_SEND_MAIL, HttpStatus.BAD_REQUEST);
        }

    }

    public HttpResponse sendQuotation(QuotationMailBodyRequest mailBodyRequest) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        Context context = new Context();
        context.setVariable("useremail", mailBodyRequest.getUserMail());
        context.setVariable("quotationnature", mailBodyRequest.getQuotationName());
        context.setVariable("brand", mailBodyRequest.getCarBrand());
        context.setVariable("framenumber", mailBodyRequest.getFrameNumber());
        context.setVariable("miles", mailBodyRequest.getDistancePassed());
        context.setVariable("governorate", mailBodyRequest.getGovernorate());
        context.setVariable("choices", mailBodyRequest.getUserChoices());

        String html = templateEngine.process("quotation-template", context);

        helper.setTo(mailBodyRequest.getMailTo());
        helper.setSubject(mailBodyRequest.getSubject());
        helper.setText(html, true);

        try {
            javaMailSender.send(mimeMessage);
            return new HttpResponse(MAIL_SEND_WITH_SUCCESS, HttpStatus.OK);
        }catch (Exception e){
            return new HttpResponse(CANNOT_SEND_MAIL, HttpStatus.BAD_REQUEST);
        }

    }

    public HttpResponse sendContact(MailBodyRequest mailBodyRequest) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        Context context = new Context();
        context.setVariable("useremail",  mailBodyRequest.getUserMail());
        context.setVariable("mailnature", mailBodyRequest.getSubject());
        context.setVariable("message", mailBodyRequest.getMessage());

        String html = templateEngine.process("contact-template", context);

        helper.setTo(mailBodyRequest.getMailTo());
        helper.setSubject(mailBodyRequest.getSubject());
        helper.setText(html, true);

        try {
            javaMailSender.send(mimeMessage);
            return new HttpResponse(MAIL_SEND_WITH_SUCCESS, HttpStatus.OK);
        }catch (Exception e){
            return new HttpResponse(CANNOT_SEND_MAIL, HttpStatus.BAD_REQUEST);
        }

    }

    public HttpResponse sendReport(ReportMailBodyRequest mailBodyRequest) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        Context context = new Context();
        context.setVariable("message", mailBodyRequest.getMessage());
        if(!mailBodyRequest.getUser().equals("no-user"))
            context.setVariable("user", mailBodyRequest.getUser());

        String html = templateEngine.process("report-template", context);

        helper.setTo(mailBodyRequest.getMailTo());
        helper.setSubject(mailBodyRequest.getSubject());
        helper.setText(html, true);

        try {
            javaMailSender.send(mimeMessage);
            return new HttpResponse(MAIL_SEND_WITH_SUCCESS, HttpStatus.OK);
        }catch (Exception e){
            return new HttpResponse(CANNOT_SEND_MAIL, HttpStatus.BAD_REQUEST);
        }

    }

    public HttpResponse verifyemail(VerificationMailBodyRequest verificationMailBodyRequest) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        Context context = new Context();
        context.setVariable("username", verificationMailBodyRequest.getLastName() + " " + verificationMailBodyRequest.getFirstName());
        context.setVariable("verificationCode", verificationMailBodyRequest.getVerificationCode());

        try {
            String encodedEmail = URLEncoder.encode(verificationMailBodyRequest.getMailTo(), StandardCharsets.UTF_8.toString());
            String verificationLink = "http://localhost:4200/verificationCode/" + encodedEmail;
            context.setVariable("verificationLink", verificationLink);
        } catch (UnsupportedEncodingException e) {
            return new HttpResponse("Failed to encode email in link", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        String html = templateEngine.process("verification-mail-template", context);

        helper.setTo(verificationMailBodyRequest.getMailTo());
        helper.setSubject(verificationMailBodyRequest.getSubject());
        helper.setText(html, true);

        try {
            javaMailSender.send(mimeMessage);
            return new HttpResponse(MAIL_SEND_WITH_SUCCESS, HttpStatus.OK);
        } catch (Exception e) {
            return new HttpResponse(CANNOT_SEND_MAIL, HttpStatus.BAD_REQUEST);
        }
    }


}
