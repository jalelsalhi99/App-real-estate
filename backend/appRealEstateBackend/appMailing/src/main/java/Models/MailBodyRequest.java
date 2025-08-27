package Models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class MailBodyRequest {

    private String mailTo;
    private String subject;
    private String message;
    private String userMail;

}
