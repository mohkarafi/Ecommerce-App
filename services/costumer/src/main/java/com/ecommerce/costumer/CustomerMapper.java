package com.ecommerce.costumer;

import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toCustomer(CustomerRequest costumerRequest) {
      return   Customer.builder()
              .id(costumerRequest.getId())
                .address(costumerRequest.getAddress())
                .email(costumerRequest.getEmail())
                .firstName(costumerRequest.getFirstName())
                .lastName(costumerRequest.getLastName())
                .build();

    }
    public CustomerResponse toCostumerRequest(Customer customer) {
     return new CustomerResponse(
             customer.getId() ,
             customer.getFirstName(),
             customer.getLastName(),
             customer.getEmail(),
             customer.getAddress()
     );

}
}
