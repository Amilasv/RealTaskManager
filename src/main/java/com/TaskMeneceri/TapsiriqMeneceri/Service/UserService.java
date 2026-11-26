package com.TaskMeneceri.TapsiriqMeneceri.Service;


import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserRegisterRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserRoleUpdateDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserUpdateRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Enums.Role;
import com.TaskMeneceri.TapsiriqMeneceri.Exception.EmailAlreadyExistsException;
import com.TaskMeneceri.TapsiriqMeneceri.Exception.UserNotFoundException;
import com.TaskMeneceri.TapsiriqMeneceri.Mapper.UserMapper;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto createUser(UserRegisterRequestDto dto){
        if (userRepository.existsByEmail(dto.getEmail())){
            throw  new EmailAlreadyExistsException("Bu email artiq istifade olunur");
        }
        User user = userMapper.toUser(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.USER);
        return userMapper.toUserResponse(userRepository.save(user));
    }

    public UserResponseDto getUserById(Long id){ //admin
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()){
            throw new UserNotFoundException("Bele bir user yoxdur");
        }
        User user1 = user.get();
        return userMapper.toUserResponse(user1);
    }

    public UserResponseDto getUserByEmail(String email){  //User
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty()){
            throw new UserNotFoundException("Bele bir user yoxdur");
        }
        User user1 = user.get();
        return userMapper.toUserResponse(user1);
    }

    public UserResponseDto updateUser(String email, UserUpdateRequestDto dto){   //User
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(" Bele bir user yoxdur "));
        user.setUsername(dto.getUsername());
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    public void deleteUser(Long id){ //Admin
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(" Bele bir User yoxdur "));
        userRepository.delete(user);
    }

    public List<UserResponseDto> getAllUsers(){ //Admin
        return userRepository.findAll().stream().map(user -> userMapper.toUserResponse(user)).toList();
    }

    public void deleteMyAccount(User owner){ //user
        userRepository.delete(owner);
    }

    public UserResponseDto createAdmin(UserRegisterRequestDto dto){
        if (userRepository.existsByEmail(dto.getEmail())){
            throw  new EmailAlreadyExistsException("Bu email artiq istifade olunur");
        }
        User user = userMapper.toUser(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ADMIN);
        return userMapper.toUserResponse(userRepository.save(user));
    }

    public UserResponseDto updateRole(User owner, UserRoleUpdateDto role){
        owner.setRole(role.getRole());
        return userMapper.toUserResponse(userRepository.save(owner));
    }



}
