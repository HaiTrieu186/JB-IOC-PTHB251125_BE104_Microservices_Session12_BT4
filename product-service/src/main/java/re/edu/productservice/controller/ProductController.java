package re.edu.productservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.productservice.dto.request.ProductUpdateRequestDTO;
import re.edu.productservice.dto.response.ApiResponse;
import re.edu.productservice.entity.Product;
import re.edu.productservice.service.ProductServiceImpl;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/products")
public class ProductController {
    private final ProductServiceImpl productService;

    @GetMapping("/{id}")
    private ResponseEntity<?> getProductById(
            @PathVariable Long id
    ) {
        Product p = productService.getProductById(id);
        ApiResponse<Product> apiResponse= ApiResponse.<Product>builder()
                .data(p)
                .message("Lấy sản phẩm thành công !")
                .status(200)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok().body(apiResponse);
    }

    @PutMapping("/{id}")
    private ResponseEntity<?> UpdateProductById(
            @PathVariable Long id,
            @RequestBody ProductUpdateRequestDTO dto
            ) {
        Product p = productService.updateProductById(id, dto);
        ApiResponse<Product> apiResponse= ApiResponse.<Product>builder()
                .data(p)
                .message("Cập nhật sản phẩm thành công !")
                .status(200)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok().body(apiResponse);
    }
}
