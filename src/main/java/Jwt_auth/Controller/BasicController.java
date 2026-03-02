package Jwt_auth.Controller;

import Jwt_auth.Service.CrudService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class BasicController {
    private CrudService crudService;

    @GetMapping("/list")
    public ResponseEntity<?> getAllCustomer(){
        return ResponseEntity.ok(crudService.getAllCustomer());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable Long id){
        return ResponseEntity.ok(crudService.getCustomer(id));
    }
}
