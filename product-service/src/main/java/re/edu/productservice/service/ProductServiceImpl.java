package re.edu.productservice.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import re.edu.productservice.dto.request.ProductUpdateRequestDTO;
import re.edu.productservice.entity.Product;
import re.edu.productservice.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl {
    private static final List<Product> products;

    static {
        products = new ArrayList<>();
        // Thuốc giảm đau hạ sốt
        products.add(new Product(
                1L, "MED001", "Paracetamol 500mg", "Vỉ",
                new BigDecimal("15000")
        ));

        // Kháng sinh
        products.add(new Product(
                2L, "MED002", "Amoxicillin 500mg", "Hộp",
                new BigDecimal("55000")
        ));

        // Trị dạ dày
        products.add(new Product(
                3L, "MED003", "Omeprazole 20mg", "Lọ",
                new BigDecimal("120000")
        ));

        // Tăng sức đề kháng
        products.add(new Product(
                4L, "MED004", "Vitamin C 1000mg", "Hộp",
                new BigDecimal("85000")
        ));

        // Kháng viêm
        products.add(new Product(
                5L, "MED005", "Ibuprofen 400mg", "Vỉ",
                new BigDecimal("25000")
        ));

        // Chống dị ứng
        products.add(new Product(
                6L, "MED006", "Cetirizine 10mg", "Vỉ",
                new BigDecimal("18000")
        ));
    }

    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        System.out.println("-->  Redis chưa có sản phẩm với ID: " + id);
        System.out.println("-->  Đang truy vấn database để lấy chi sản phẩm có ID: " + id);

        return products.stream()
                .filter(p ->  p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với ID: " + id));
    }

    @CacheEvict(value = "products", key= "#id")
    public Product updateProductById(Long id, ProductUpdateRequestDTO dto){
        Product product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: "+ id));

        product.setName(
                dto.getName() != null ? dto.getName() : product.getName()
        );
        product.setPrice(
                dto.getPrice() != null ? dto.getPrice() : product.getPrice()
        );
        return product;
    }
}
