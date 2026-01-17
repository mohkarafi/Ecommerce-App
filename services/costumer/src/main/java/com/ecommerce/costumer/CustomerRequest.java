package com.ecommerce.costumer;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CustomerRequest {
    private String id;
    private  String firstName;
    private  String lastName;
    private  String email;
    private Address address;
}
