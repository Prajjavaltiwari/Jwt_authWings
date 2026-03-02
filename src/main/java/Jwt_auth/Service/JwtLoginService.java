package Jwt_auth.Service;

import Jwt_auth.Model.Customer;
import Jwt_auth.Repo.CustomerRepo;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class JwtLoginService implements UserDetailsService {
    private CustomerRepo customerRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Customer customer = customerRepo.findByEmailId(email);
        if(customer==null) throw new UsernameNotFoundException("Customer not found!" + email);

        return buildUserForAuthentication(customer);
    }

    private UserDetails buildUserForAuthentication(Customer customer) {
        List<GrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority(customer.getRoles().toString()));
        return new User(customer.getEmailId(),customer.getPassword(),authorities);
    }
}
