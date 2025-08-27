package Models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class PasswordMailBodyRequest extends MailBodyRequest{

    private String password;
    private String firstName;
    private String lastName;

}
