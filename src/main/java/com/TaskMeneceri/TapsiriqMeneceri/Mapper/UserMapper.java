package com.TaskMeneceri.TapsiriqMeneceri.Mapper;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserRegisterRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {


    public User toUser(UserRegisterRequestDto dto){
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }

    public UserResponseDto toUserResponse(User user){
        UserResponseDto dto = new UserResponseDto();
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        return dto;
    }

}
