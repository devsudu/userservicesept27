package dev.sudu.userservicesept27.services;

import dev.sudu.userservicesept27.exceptions.InvalidTokenException;
import dev.sudu.userservicesept27.repositories.TokenRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtParser;

import dev.sudu.userservicesept27.models.Token;
import dev.sudu.userservicesept27.models.User;
import dev.sudu.userservicesept27.repositories.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;

@Service
public class UserServiceImpl implements UserService {
    private final TokenRepository tokenRepository;
    private UserRepository userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private SecretKey secretKey;

    public UserServiceImpl(UserRepository userRepository,
                           BCryptPasswordEncoder bCryptPasswordEncoder,
                           SecretKey  secretKey, TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.secretKey = secretKey;
        this.tokenRepository = tokenRepository;
    }

    @Override
    public User signup(String name, String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if(optionalUser.isPresent()) {
            throw new RuntimeException("User with email "+email+" already exists");
        }

        return userRepository.save(
                User.getBuilder().setName(name).setEmail(email).setPassword(bCryptPasswordEncoder.encode(password)).build()
        );
    }

    @Override
    public Token login(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if(optionalUser.isEmpty()){
            throw new RuntimeException("Please register to sign in");
        }

        if(!bCryptPasswordEncoder.matches(password, optionalUser.get().getPassword())){
            throw new BadCredentialsException("Wrong password");
        }

        List<Token> tokenList = tokenRepository.findAllByUserAndIsActive(optionalUser.get(), true);
        if(!tokenList.isEmpty()){
            tokenList.stream().iterator().forEachRemaining(token -> token.setIsActive(false));
            tokenRepository.saveAll(tokenList);
        }

        Map<String,Object> claims = new HashMap<>();
        claims.put("email", optionalUser.get().getEmail());
        claims.put("iss", "sudu.com");
        Long expiryAt = System.currentTimeMillis() + 3600;
        claims.put("exp", System.currentTimeMillis() + 3600);

        String token = Jwts.builder().claims(claims).signWith(secretKey).compact();

        return tokenRepository.save(Token.getBuilder().setToken(token).setExpiryAt(expiryAt).setIsActive(true).setUser(optionalUser.get()).build());
    }

    @Override
    public Token validateToken(String token) throws InvalidTokenException {
        JwtParser jwtParser = Jwts.parser().verifyWith(secretKey).build();
        Claims claims = jwtParser.parseSignedClaims(token).getPayload();

        Long expiryAt = (Long) claims.get("exp");

        if(expiryAt < new Date().getTime()){
            // token is invalid
            throw new InvalidTokenException("Invalid token");
        }

        Optional<Token> optionalToken = tokenRepository.findByToken(token);
        return optionalToken.get();
    }

    @Override
    public Token logout(String token) {
        Optional<Token> optionalToken = tokenRepository.findByToken(token);

        if(optionalToken.isEmpty()){
            throw new RuntimeException("Invalid token");
        }

        optionalToken.get().setIsActive(false);
        return tokenRepository.save(optionalToken.get());
    }
}
