package com.dylan.sweeandbutter3.dto.users.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateRequest {

    @NotBlank
    private String firstname;
    
    @NotBlank
    private String lastname;

    @NotBlank 
    @Email
    private String email;

    @NotBlank
    private int contactnumber;

    @NotBlank
    private String password;

    @NotNull
    private int location_id;

    @NotNull
    private int role_id;

    @NotNull
    private int department_id;

}
