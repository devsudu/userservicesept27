package dev.sudu.userservicesept27.controllers;

import dev.sudu.userservicesept27.dtos.RoleRequestDto;
import dev.sudu.userservicesept27.dtos.RoleResponseDto;
import dev.sudu.userservicesept27.dtos.UpdateRoleRequestDto;
import dev.sudu.userservicesept27.models.Role;
import dev.sudu.userservicesept27.services.RoleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
public class RoleController {
    private RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public RoleResponseDto addRole(@RequestBody RoleRequestDto roleRequestDto) {
        Role role = roleService.addRole(roleRequestDto.getRoleName());
        return RoleResponseDto.from(role);
    }

    @PatchMapping
    public RoleResponseDto updateRole(@RequestBody UpdateRoleRequestDto updateRoleRequestDto) {
        Role role = roleService.updateRole(updateRoleRequestDto.getRoleId(), updateRoleRequestDto.getRoleName());
        return RoleResponseDto.from(role);
    }

    @DeleteMapping("/{role_id}")
    public RoleResponseDto deleteRole(@PathVariable("role_id") Long roleId) {
        Role role = roleService.deleteRole(roleId);
        return RoleResponseDto.from(role);
    }
}
