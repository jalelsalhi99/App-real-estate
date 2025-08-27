package Controllers;

import Models.MailBodyRequest;
import Models.PasswordMailBodyRequest;
import Models.QuotationMailBodyRequest;
import Models.ReportMailBodyRequest;
import Models.VerificationMailBodyRequest;
import Services.EmailService;
import Utils.HttpResponse;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mail")
@CrossOrigin( origins = "http://localhost:4200" )
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/sendpassword")
    public HttpResponse sendPassword(@RequestBody PasswordMailBodyRequest mailBodyRequest) throws MessagingException {
        HttpResponse httpResponse = emailService.sendEmail(mailBodyRequest);
        return httpResponse;
    }

    @PostMapping("/sendquotation")
    public HttpResponse sendQuotation(@RequestBody QuotationMailBodyRequest mailBodyRequest) throws MessagingException {
        HttpResponse httpResponse = emailService.sendQuotation(mailBodyRequest);
        return httpResponse;
    }

    @PostMapping("/sendcontact")
    public HttpResponse sendContact(@RequestBody MailBodyRequest mailBodyRequest) throws MessagingException {
        HttpResponse httpResponse = emailService.sendContact(mailBodyRequest);
        return httpResponse;
    }

    @PostMapping("/sendreport")
    public HttpResponse sendReport(@RequestBody ReportMailBodyRequest reportMailBodyRequest) throws MessagingException {
        HttpResponse httpResponse = emailService.sendReport(reportMailBodyRequest);
        return httpResponse;
    }

    @PostMapping("/verifyemail")
    public HttpResponse verifyemail(@RequestBody VerificationMailBodyRequest verificationMailBodyRequest) throws MessagingException {
        HttpResponse httpResponse = emailService.verifyemail(verificationMailBodyRequest);
        return httpResponse;
    }

}
