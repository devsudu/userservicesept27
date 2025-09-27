package dev.sudu.userservicesept27.services;

import dev.sudu.userservicesept27.models.Role;

public interface RoleService {

    Role addRole(String name);

    Role updateRole(Long role_id, String name);

    Role deleteRole(Long role_id);
}
