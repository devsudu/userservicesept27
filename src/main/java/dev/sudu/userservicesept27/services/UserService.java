package dev.sudu.userservicesept27.services;

import dev.sudu.userservicesept27.dtos.LoginRequestDto;
import dev.sudu.userservicesept27.dtos.SignUpRequestDto;
import dev.sudu.userservicesept27.dtos.TokenResponseDto;
import dev.sudu.userservicesept27.exceptions.InvalidTokenException;
import dev.sudu.userservicesept27.models.Token;
import dev.sudu.userservicesept27.models.User;

public interface UserService {
    User signup(String name, String email, String password);

    Token login(String email, String password);

    Token validateToken(String token) throws InvalidTokenException;

    Token logout(String token);
}
