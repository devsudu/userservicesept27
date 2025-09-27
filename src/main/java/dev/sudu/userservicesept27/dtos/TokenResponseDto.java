package dev.sudu.userservicesept27.dtos;

import dev.sudu.userservicesept27.models.Token;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TokenResponseDto {
    private String token;
    private Boolean isActive;
    private String email;
    private Long expiryAt;

    public static TokenResponseDto from(Token token) {
        if(token == null) return null;

        TokenResponseDto tokenResponseDto = new TokenResponseDto();
        tokenResponseDto.setToken(token.getToken());
        tokenResponseDto.setEmail(token.getUser().getEmail());
        tokenResponseDto.setExpiryAt(token.getExpiryAt());
        tokenResponseDto.setIsActive(token.getIsActive());
        return tokenResponseDto;
    }
}
