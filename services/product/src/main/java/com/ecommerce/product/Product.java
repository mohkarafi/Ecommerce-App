package com.ecommerce.product;

import com.ecommerce.category.Category;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String name ;
    private String description ;
    private double availableQuantity ;
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name = "category_Id")
    private Category category ;

}
