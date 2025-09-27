package dev.sudu.userservicesept27.configs;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;

@Configuration
public class AppConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecretKey secretKey() {
        // algo
        MacAlgorithm macAlgorithm = Jwts.SIG.HS256;

        // signature
        SecretKey secretKey = macAlgorithm.key().build();

        return secretKey;
    }

//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http.csrf().disable();
//        http.cors().disable();
//        return http.authorizeHttpRequests(authorizeRequests -> {
//            authorizeRequests.anyRequest().permitAll();
//        }).build();
//    }
}
