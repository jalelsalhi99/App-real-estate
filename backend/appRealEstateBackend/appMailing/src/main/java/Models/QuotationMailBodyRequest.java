package Models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@ToString
@Getter
@Setter
public class QuotationMailBodyRequest extends MailBodyRequest{

    private String carBrand;
    private String quotationName;
    private String frameNumber;
    private String distancePassed;
    private String governorate;
    private List<String> userChoices;
}
