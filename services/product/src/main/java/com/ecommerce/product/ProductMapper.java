package com.ecommerce.product;

import com.ecommerce.category.Category;
import org.springframework.stereotype.Service;

@Service
public class ProductMapper {

    public final Product toProduct(ProductRequest productRequest) {
      return   Product.builder()
                .id(productRequest.id())
                .availableQuantity(productRequest.availableQuantity())
                .description(productRequest.description())
                .price(productRequest.price())
                .name(productRequest.name())
                .category((Category.builder()
                      .id(productRequest.categoryId())
                      .build()))
                .build();
    }

    public final ProductResponse toProductResponse(Product product){
     return ProductResponse.builder()
                .id(product.getId())
                .availableQuantity(product.getAvailableQuantity())
                .description(product.getDescription())
                .price(product.getPrice())
                .name(product.getName())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .categoryDescription(product.getCategory().getDescription())
                .build();
    }

    public final ProductPurchaseResponse toProductPurchaseResponse(Product product , double quantity){
        return new  ProductPurchaseResponse(
                product.getId(),
                product.getDescription(),
                product.getName(),
                product.getPrice(),
                quantity

        );
    }
}
