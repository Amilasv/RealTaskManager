package com.TaskMeneceri.TapsiriqMeneceri.Controller;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserRegisterRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserRoleUpdateDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Security.CustomUserDetails;
import com.TaskMeneceri.TapsiriqMeneceri.Service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/{id}")
    public UserResponseDto getUserByid(@PathVariable Long id){

        return userService.getUserById(id);

    }

    @DeleteMapping("/user/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }

    @PostMapping("/user")
    public UserResponseDto createAdmin(@RequestBody UserRegisterRequestDto dto){
        return userService.createAdmin(dto);
    }

    @PutMapping("/users")
    public UserResponseDto updateRole(@AuthenticationPrincipal CustomUserDetails userDetails , @RequestBody UserRoleUpdateDto dto){
        User user = userDetails.getUser();
        return userService.updateRole(user , dto);
    }

    @GetMapping("/users")
    public List<UserResponseDto> getAllUsers(){
        return userService.getAllUsers();
    }

}
