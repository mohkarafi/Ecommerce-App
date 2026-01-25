package com.ecommerce.product;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {
    public final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/Add")
    public void addProduct(
           @RequestBody @Valid ProductRequest request) {
           productService.addProduct(request);
    }

    @PostMapping("/products")
    public ResponseEntity<List<ProductResponse>> findAllProducts() {
        return ResponseEntity.ok(productService.findAllProducts());
    }


    @PostMapping("/{id}")
   public  ResponseEntity<List<ProductResponse>> findByCategoryId(@PathVariable("id") Long categoryId){
        return ResponseEntity.ok(productService.findByCategoryId(categoryId));
    }


    public ResponseEntity<List<ProductPurchaseResponse>> purchaseProducts(
            @RequestBody List<ProductPurchaseRequest> request
    ){
      return ResponseEntity.ok(productService.purchaseProducts(request));
    }
}
