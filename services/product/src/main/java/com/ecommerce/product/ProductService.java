package com.ecommerce.product;

import com.ecommerce.exceptions.ProductPurchaseException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    public  ProductRepository productRepository;
    public  ProductMapper productMapper;

    public void addProduct(ProductRequest request) {
        Product product = productMapper.toProduct(request);
        Product savedProduct =  productRepository.save(product);
    }

    public List<ProductResponse> findAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductResponse> productsRes = products.stream().map(productMapper::toProductResponse).toList();
        return productsRes;
    }


    List<ProductResponse> findByCategoryId(Long categoryId){
        List<Product> products = productRepository.findByCategoryId(categoryId);
        if(products.isEmpty()){
            throw new EntityNotFoundException("Product with id " + categoryId + " not found");
        }
        List<ProductResponse> productsRes = products.stream().map(productMapper::toProductResponse).toList();
        return productsRes;
    }

//
//    public  List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> request) {
//     var ProductIds = request.stream().map(ProductPurchaseRequest::productId).toList();
//     var storedProducts = productRepository.findAllByIdInOrderById(ProductIds);
//     if(ProductIds.size() != storedProducts.size()) {
//         throw new ProductPurchaseException("One or more products does not exist");
//     }
//     var storedRequest = request
//             .stream()
//             .sorted(Comparator.comparing(ProductPurchaseRequest::productId))
//             .toList();
//     var purchaseProduct = new ArrayList<ProductPurchaseResponse>();
//     for(int i = 0 ; i < storedRequest.size() ; i++) {
//         var product = storedProducts.get(i);
//         var productRequest = storedRequest.get(i);
//         if(productRequest.quantity() <= product.getAvailableQuantity() ){
//             throw new ProductPurchaseException("Insufficient stock quantity for product " + productRequest.productId());
//         }
//         var quantityUpdated = product.getAvailableQuantity() - productRequest.quantity() ;
//         product.setAvailableQuantity(quantityUpdated);
//         productRepository.save(product);
//         purchaseProduct.add(productMapper.toProductPurchaseResponse(product , quantityUpdated));
//     }
//     return purchaseProduct;
//    }


    @Transactional(rollbackOn = ProductPurchaseException.class)
    public List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> request ){
        var productsIds = request.stream().map(ProductPurchaseRequest::productId).toList();
        var storedProducts = productRepository.findAllByIdInOrderById(productsIds);
        if(productsIds.size() != storedProducts.size()){
            throw new ProductPurchaseException("There were not enough products to purchase");
        }
        var purchaseProducts = new ArrayList<ProductPurchaseResponse>();
        var storedRequest = request.stream().sorted(Comparator.comparing(ProductPurchaseRequest::productId)).toList();
        for (int i = 0 ; i < storedRequest.size() ; i++){
            var product = storedProducts.get(i);
            var productRequest = storedRequest.get(i);
            if(product.getAvailableQuantity() < productRequest.quantity()){
                throw new ProductPurchaseException("Insufficient quantity for this product" );
            }
            var quantityUpdated =  product.getAvailableQuantity() - productRequest.quantity() ;
            product.setAvailableQuantity(quantityUpdated);
            purchaseProducts.add(productMapper.toProductPurchaseResponse(product , quantityUpdated));
        }
        return purchaseProducts;
    }
}
