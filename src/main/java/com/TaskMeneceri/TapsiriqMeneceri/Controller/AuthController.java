    package com.TaskMeneceri.TapsiriqMeneceri.Controller;

    import com.TaskMeneceri.TapsiriqMeneceri.DTO.AuthResponseDto;
    import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserLoginRequestDto;
    import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserRegisterRequestDto;
    import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserResponseDto;
    import com.TaskMeneceri.TapsiriqMeneceri.Service.AuthService;
    import com.TaskMeneceri.TapsiriqMeneceri.Service.UserService;
    import jakarta.validation.Valid;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;

    @RestController
    @RequestMapping("/auth")
    public class AuthController {

        private final AuthService authService;
        private final UserService userService;

        public AuthController(AuthService authService, UserService userService) {
            this.authService = authService;
            this.userService = userService;
        }


        @PostMapping("/register")
        public UserResponseDto register(@Valid @RequestBody UserRegisterRequestDto dto){
            return userService.createUser(dto);
        }

        @PostMapping("/login")
        public AuthResponseDto logIn(@Valid @RequestBody UserLoginRequestDto dto){
            return authService.login(dto);
        }

    }
