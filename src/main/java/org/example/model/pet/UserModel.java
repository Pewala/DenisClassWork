package org.example.model.pet;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserModel {
    private long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private int userStatus;

}