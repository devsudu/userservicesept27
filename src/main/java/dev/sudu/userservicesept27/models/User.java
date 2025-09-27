package dev.sudu.userservicesept27.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
public class User extends BaseModel {
    private String name;
    private String email;
    private String password;
    @ManyToMany(cascade = CascadeType.PERSIST)
    private List<Role> roles;

    // User Role  ==> M:M
    //   1   M
    //   M   1

    public User() {}

    public User(UserBuilder userBuilder) {
        if(userBuilder.name.isBlank()){
            throw new IllegalArgumentException("Name cannot be blank.");
        }

        if(userBuilder.email.isBlank()){
            throw new IllegalArgumentException("Email cannot be blank.");
        }

        if(userBuilder.password.isBlank()){
            throw new IllegalArgumentException("Password cannot be blank.");
        }

        List<Role> roles = new ArrayList<>();
        roles.add(Role.getBuilder().setName("user").build());

        this.name = userBuilder.name;
        this.email = userBuilder.email;
        this.password = userBuilder.password;
        this.roles = roles;
    }

    public static UserBuilder getBuilder() {
        return new UserBuilder();
    }

    public static class UserBuilder {
        private String name;
        private String email;
        private String password;

        public String getName() {
            return name;
        }

        public UserBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public String getEmail() {
            return email;
        }

        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public String getPassword() {
            return password;
        }

        public UserBuilder setPassword(String password) {
            this.password = password;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
