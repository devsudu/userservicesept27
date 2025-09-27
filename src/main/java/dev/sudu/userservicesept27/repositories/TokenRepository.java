package dev.sudu.userservicesept27.repositories;

import dev.sudu.userservicesept27.models.Token;
import dev.sudu.userservicesept27.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    List<Token> findAllByUserAndIsActiveAndExpiryAtAfter(User user, Boolean isActive, Long currentTime);

    List<Token>  findAllByUserAndIsActiveAndExpiryAtGreaterThan(User user, Boolean isActive, Long currentTime);

    List<Token> findAllByUserAndIsActive(User user, Boolean isActive);

    Optional<Token> findByToken(String token);

}
