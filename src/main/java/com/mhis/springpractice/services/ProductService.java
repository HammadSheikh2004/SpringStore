package com.mhis.springpractice.services;

import com.mhis.springpractice.dto.ProductDTO;
import com.mhis.springpractice.entities.Products;
import com.mhis.springpractice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    @Autowired
    private final ProductRepository _productRepo;

    public ProductDTO createProductService(ProductDTO proDto) {
        Products product = Products.builder()
                .ProductId(proDto.getProductId())
                .ProductName(proDto.getProductName())
                .ProductPrice(proDto.getProductPrice())
                .ProductQuantity(proDto.getProductQuantity()).build();

        Products savedProducts = _productRepo.save(product);

        return ProductDTO.builder()
                .productId(savedProducts.getProductId())
                .productName(savedProducts.getProductName())
                .productPrice(savedProducts.getProductPrice())
                .productQuantity(savedProducts.getProductQuantity()).build();
    }

    public List<ProductDTO> getAllProducts() {
        List<Products> products = _productRepo.findAll();
        return products.stream().
                map(product -> ProductDTO.builder().productId(product.getProductId()).productName(product.getProductName())
                        .productPrice(product.getProductPrice()).productQuantity(product.getProductQuantity()).build()).toList();
    }

    public ProductDTO getProductById(Integer id) {
        Products productById = _productRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not Found!"
                ));

        return ProductDTO.builder()
                .productId(productById.getProductId())
                .productName(productById.getProductName())
                .productPrice(productById.getProductPrice())
                .productQuantity(productById.getProductQuantity()).build();
    }

    public ProductDTO updateProduct(ProductDTO productDTO, Integer id) {
        Products existingId = _productRepo.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Product Not Found by this id: " + id
        ));

        if (productDTO.getProductName() != null) {
            existingId.setProductName(productDTO.getProductName());
        }

        if (productDTO.getProductPrice() != null) {
            existingId.setProductPrice(productDTO.getProductPrice());
        }

        if (productDTO.getProductQuantity() != null) {
            existingId.setProductQuantity(productDTO.getProductQuantity());
        }

        Products updatedProduct = _productRepo.save(existingId);

        return ProductDTO.builder()
                .productId(updatedProduct.getProductId())
                .productName(updatedProduct.getProductName())
                .productPrice(updatedProduct.getProductPrice())
                .productQuantity(updatedProduct.getProductQuantity()).build();
    }

    public boolean deleteProduct(Integer id) {
        Products products = _productRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product Id is not found!"
                ));
        _productRepo.delete(products);
        return true;
    }


}




