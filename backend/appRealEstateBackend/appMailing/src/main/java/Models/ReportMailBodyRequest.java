package Models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@ToString
@Getter
@Setter
public class ReportMailBodyRequest extends MailBodyRequest{

    private String user;
}
