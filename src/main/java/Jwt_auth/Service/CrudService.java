package Jwt_auth.Service;


import Jwt_auth.Model.Customer;
import Jwt_auth.Repo.CustomerRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CrudService {

    @Autowired
    private CustomerRepo customerRepo;

    public ResponseEntity<Object> getAllCustomer() {
        List<Customer> customer = customerRepo.findAll();
        if(customer.isEmpty()){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(customer,HttpStatus.OK);
    }

    public Object getCustomer(Long id) {
        Customer customer = customerRepo.findByCustomerId(id);
        if(customer==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(customer,HttpStatus.OK);
    }
}
