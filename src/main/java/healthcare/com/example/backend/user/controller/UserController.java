package healthcare.com.example.backend.user.controller;

import healthcare.com.example.backend.user.dto.LoginRequest;
import healthcare.com.example.backend.user.dto.UserSignupRequest;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    // 회원가입
    @PostMapping("/signup")
    public String signup(@RequestBody UserSignupRequest request) {
        try {
            userService.signup(request);
            return "회원가입 완료";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    // 로그인
    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {

        return userService.login(request);
    }
}