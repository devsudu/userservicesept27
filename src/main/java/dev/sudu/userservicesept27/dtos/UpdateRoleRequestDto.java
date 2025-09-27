package dev.sudu.userservicesept27.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRoleRequestDto {
    private Long roleId;
    private String roleName;
}
