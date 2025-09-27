package dev.sudu.userservicesept27.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Role extends BaseModel {
    private String name;

    public Role() {}

    public Role(RoleBuilder roleBuilder) {
        if(roleBuilder.name.isBlank()){
            throw new IllegalArgumentException("Role name cannot be blank");
        }
        this.name = roleBuilder.name;
    }

    public static RoleBuilder getBuilder() {
        return new RoleBuilder();
    }

    public static class RoleBuilder {
        private String name;

        public String getName() {
            return name;
        }

        public RoleBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public Role build() {
            return new Role(this);
        }
    }
}
