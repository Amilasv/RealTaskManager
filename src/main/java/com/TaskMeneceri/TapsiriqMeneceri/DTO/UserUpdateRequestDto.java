package com.TaskMeneceri.TapsiriqMeneceri.DTO;

import jakarta.validation.constraints.NotBlank;

public class UserUpdateRequestDto {


    @NotBlank
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}


