package com.ecommerce.costumer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;


    @PostMapping("/Add")
    public ResponseEntity<String> createCustomer(@RequestBody @Valid CustomerRequest customerRequest) {
        return ResponseEntity.ok(customerService.createCustomer(customerRequest));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable String id , @RequestBody @Valid CustomerRequest customerRequest){
        return ResponseEntity.accepted().body(customerService.updateCustomer(id , customerRequest));
    }

    @GetMapping("/customers")
    public ResponseEntity<List<CustomerResponse>> getCustomers() {
     return  ResponseEntity.ok(customerService.findAllCustomers());
    }

    @GetMapping("/customersByAddress/{address}")
    public ResponseEntity<List<CustomerResponse>> getCustomersByAddress(@PathVariable String address) {
        return  ResponseEntity.ok(customerService.findCustomerByAddress(address));
    }
    @DeleteMapping("/delet/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable String id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.accepted().build();
    }
}
