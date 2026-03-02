package Jwt_auth.Model;

import lombok.Data;

import java.util.Set;

@Data
public class LoginDto {

    private String emailId;

    private String customerPassword;

    private Set<Roles> roles;

}
