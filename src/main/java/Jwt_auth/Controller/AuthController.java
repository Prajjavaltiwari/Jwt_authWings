package Jwt_auth.Controller;

import Jwt_auth.Auth_Config.JwtServices;
import Jwt_auth.Model.LoginDto;

import Jwt_auth.Service.JwtLoginService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
@NoArgsConstructor
public class AuthController {

   private AuthenticationManager authenticationManager;
   private JwtLoginService jwtLoginService;
   private JwtServices jwtServices;

    @PostMapping("/login")
    private ResponseEntity<?> customerLogin(@RequestBody LoginDto loginDto) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getEmailId(), loginDto.getCustomerPassword())
            );

            UserDetails userDetails = jwtLoginService.loadUserByUsername(loginDto.getEmailId());
            String jwt = jwtServices.generateToken(userDetails);

            Map<String, Object> response = new HashMap<>();
            response.put("jwt", jwt);
            response.put("status", HttpStatus.OK.value());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}