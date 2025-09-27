package dev.sudu.userservicesept27.dtos;

import dev.sudu.userservicesept27.models.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleResponseDto {
    private Long roleId;
    private String roleName;

    public static RoleResponseDto from(Role role) {
        if(role == null) return null;

        RoleResponseDto roleResponseDto = new RoleResponseDto();
        roleResponseDto.setRoleId(role.getId());
        roleResponseDto.setRoleName(role.getName());
        return roleResponseDto;
    }
}
