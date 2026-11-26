package com.TaskMeneceri.TapsiriqMeneceri.Controller;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserUpdateRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Security.CustomUserDetails;
import com.TaskMeneceri.TapsiriqMeneceri.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/me")
    public UserResponseDto getMyProfile(@AuthenticationPrincipal CustomUserDetails userDetails){
        User user = userDetails.getUser();
        return userService.getUserByEmail(user.getEmail());
    }

    @PutMapping("/me")
    public UserResponseDto updateUser(@AuthenticationPrincipal CustomUserDetails userDetails , @Valid @RequestBody UserUpdateRequestDto dto){
        User user = userDetails.getUser();
        return userService.updateUser(user.getEmail() , dto);
    }

    @DeleteMapping("/me")
    public void deleteMyAccount(@AuthenticationPrincipal CustomUserDetails userDetails){
        User user = userDetails.getUser();
        userService.deleteMyAccount(user);
    }

}
