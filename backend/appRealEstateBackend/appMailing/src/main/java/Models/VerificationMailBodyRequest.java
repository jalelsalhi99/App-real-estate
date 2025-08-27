package Models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class VerificationMailBodyRequest extends MailBodyRequest{

    private String verificationCode;
    private String firstName;
    private String lastName;

}
