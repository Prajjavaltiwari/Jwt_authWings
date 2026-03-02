package Jwt_auth.Repo;


import Jwt_auth.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long> {
     List<Customer> findAll();

     Customer findByCustomerId(Long CustomerId);

     Customer findByEmailId(String email);
}
