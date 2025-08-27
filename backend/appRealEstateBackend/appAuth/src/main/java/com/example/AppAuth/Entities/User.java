package com.example.AppAuth.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {

    @Field(value = "firstName")
    private String firstName;

    @Field(value = "lastName")
    private String lastName;

    @Field(value = "email")
    private String email;

    @Field(value = "password")
    private String password;

    @Field(value = "birthday")
    private Date birthday;

    @Field(value = "phoneNumber")
    private String phoneNumber;

    @Field(value = "address")
    private String address;
}
