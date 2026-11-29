package com.TaskMeneceri.TapsiriqMeneceri.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserRegisterRequestDto {

    @NotNull
    @NotBlank
    @Size(min = 3, max = 20, message = "İstifadəçi adı 3-20 simvol aralığında daxil edilməlidir")
    private String username;


    @NotBlank
    @NotNull
    @Email
    private String email;


    @NotBlank
    @NotNull
    @Size(min = 8 , max = 25)
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
