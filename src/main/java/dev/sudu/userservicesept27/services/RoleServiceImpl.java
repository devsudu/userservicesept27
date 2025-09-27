package dev.sudu.userservicesept27.services;

import dev.sudu.userservicesept27.models.Role;
import dev.sudu.userservicesept27.repositories.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {
    private RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }


    @Override
    public Role addRole(String name) {
        if(name.isBlank()){
            throw new IllegalArgumentException("Name cannot be blank");
        }

        Optional<Role> fetchedRole = roleRepository.findRoleByName(name);

        if(fetchedRole.isPresent()){
            throw new IllegalArgumentException("Role with name "+fetchedRole.get().getName()+" already exists");
        }

        return roleRepository.save(Role.getBuilder().setName(name).build());
    }

    @Override
    public Role updateRole(Long role_id, String name) {
        if(name.isBlank()){
            throw new IllegalArgumentException("Name cannot be blank");
        }

        Optional<Role> fetchedRole = roleRepository.findById(role_id);

        if(fetchedRole.isEmpty()){
            throw new IllegalArgumentException("Role with id "+role_id+" does not exist");
        }

        Role roleToSave = fetchedRole.get();
        roleToSave.setName(name);
        return roleRepository.save(roleToSave);

    }

    @Override
    public Role deleteRole(Long role_id) {
        if(role_id == null){
            throw new IllegalArgumentException("Role id cannot be null");
        }

        Optional<Role> fetchedRole = roleRepository.findById(role_id);

        if(fetchedRole.isEmpty()){
            throw new IllegalArgumentException("Role with id "+role_id+" does not exist");
        }

        roleRepository.delete(fetchedRole.get());
        return fetchedRole.get();
    }
}
