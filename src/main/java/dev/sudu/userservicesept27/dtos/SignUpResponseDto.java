package dev.sudu.userservicesept27.dtos;

import dev.sudu.userservicesept27.models.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpResponseDto {
    private String name;
    private String email;

    public static SignUpResponseDto from(User user){
        if(user == null) return null;

        SignUpResponseDto signUpResponseDto = new SignUpResponseDto();
        signUpResponseDto.setName(user.getName());
        signUpResponseDto.setEmail(user.getEmail());
        return signUpResponseDto;
    }
}
