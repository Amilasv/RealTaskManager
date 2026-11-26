package com.TaskMeneceri.TapsiriqMeneceri.DTO;

import com.TaskMeneceri.TapsiriqMeneceri.Enums.Role;
import jakarta.validation.constraints.NotNull;

public class UserRoleUpdateDto {

    @NotNull
    private Role role;

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}

