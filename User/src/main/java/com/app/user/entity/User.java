package com.app.user.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document("users")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String id;

    private String userFullName;

    @Indexed(unique = true)
    private String userPhonenumber;

    private Date userBirthday;
    private String userGender;

    private Address userAddress;

    @Email
    @Indexed(unique = true)
    private String userEmail;

    private String userAvatar;
    private Boolean userActive;

    @NotBlank
    @Indexed(unique = true)
    private String userName;

    @NotBlank
    private String password;

    private Date userCreateAt;
    private Date userUpdateAt;

    private String roleId;
}
