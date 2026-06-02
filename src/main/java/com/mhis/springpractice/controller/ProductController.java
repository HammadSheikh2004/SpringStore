package com.mhis.springpractice.controller;

import com.mhis.springpractice.dto.ProductDTO;
import com.mhis.springpractice.helper.ApiResponse;
import com.mhis.springpractice.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService _productService;

    public ProductController(ProductService productService) {
        _productService = productService;
    }

    @PostMapping("/createProduct")
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        ProductDTO result = _productService.createProductService(productDTO);
        ApiResponse<ProductDTO> response = new ApiResponse<>(true, "Product Create Successfully!", result);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/fetchAllProducts")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> fetchAllProducts() {
        List<ProductDTO> result = _productService.getAllProducts();
        ApiResponse<List<ProductDTO>> response =
                new ApiResponse<>(true, "Fetched All Products!",
                        result);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/fetchProductById/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> fetchProductById(@PathVariable Integer id) {
        ProductDTO result = _productService.getProductById(id);
        ApiResponse<ProductDTO> response = new ApiResponse<>(true, "Fetch " +
                "Product By Id!", result);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/updateProduct/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(@PathVariable Integer id, @RequestBody ProductDTO productDTO) {
        ProductDTO result = _productService.updateProduct(productDTO, id);
        ApiResponse<ProductDTO> response = new ApiResponse<>(true, "Update " +
                "Product Successfully!", result);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteProduct(@PathVariable Integer id) {
        _productService.deleteProduct(id);
        ApiResponse<Boolean> response = new ApiResponse<>(true, "Product " +
                "Deleted successfully!");
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
