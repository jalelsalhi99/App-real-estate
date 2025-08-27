package com.example.AppRealEstate.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class User {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Date birthday;
    private String phone;
    private String address;
}
