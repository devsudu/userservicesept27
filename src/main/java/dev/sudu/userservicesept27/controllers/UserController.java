package dev.sudu.userservicesept27.controllers;

import dev.sudu.userservicesept27.dtos.LoginRequestDto;
import dev.sudu.userservicesept27.dtos.SignUpRequestDto;
import dev.sudu.userservicesept27.dtos.SignUpResponseDto;
import dev.sudu.userservicesept27.dtos.TokenResponseDto;
import dev.sudu.userservicesept27.exceptions.InvalidTokenException;
import dev.sudu.userservicesept27.models.Token;
import dev.sudu.userservicesept27.models.User;
import dev.sudu.userservicesept27.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public SignUpResponseDto signup(@RequestBody SignUpRequestDto signUpRequestDto){
        User user = userService.signup(signUpRequestDto.getName(), signUpRequestDto.getEmail(), signUpRequestDto.getPassword());
        return SignUpResponseDto.from(user);
    }

    @PostMapping("/login")
    public TokenResponseDto login(@RequestBody LoginRequestDto loginRequestDto){
        Token token = userService.login(loginRequestDto.getEmail(), loginRequestDto.getPassword());
        return TokenResponseDto.from(token);
    }

    @PatchMapping("/validate/{tokenValue}")
    public TokenResponseDto validateToken(@PathVariable("tokenValue") String tokenValue) throws InvalidTokenException {
        Token token = userService.validateToken(tokenValue);
        return TokenResponseDto.from(token);
    }

    @PatchMapping("/logout/{tokenValue}")
    public TokenResponseDto logout(@PathVariable("tokenValue") String tokenValue) throws InvalidTokenException {
        Token token = userService.logout(tokenValue);
        return TokenResponseDto.from(token);
    }
}
