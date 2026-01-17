package com.ecommerce.costumer;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Address {
    private String city;
    private String houseNumber ;
    private String street ;
    private String zipCode ;
}
