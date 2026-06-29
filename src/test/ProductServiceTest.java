package com.ecommerce;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ProductService — Business Tier
 */
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    private Category electronics;
    private Product laptop;

    @BeforeEach
    void setUp() {
        electronics = Category.builder().id(1L).name("Electronics").build();
        laptop = Product.builder()
            .id(1L)
            .name("Laptop Pro")
            .description("Powerful laptop")
            .price(BigDecimal.valueOf(65999))
            .stockQuantity(10)
            .category(electronics)
            .build();
    }

    @Test
    @DisplayName("Should return all products")
    void getAllProducts_returnsAll() {
        when(productRepository.findAll()).thenReturn(Arrays.asList(laptop));

        List<Product> result = productService.getAllProducts();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Laptop Pro");
        verify(productRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return product by ID")
    void getProductById_found() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(laptop));

        Optional<Product> result = productService.getProductById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getPrice()).isEqualByComparingTo("65999");
    }

    @Test
    @DisplayName("Should return empty for missing product")
    void getProductById_notFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Product> result = productService.getProductById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Should reduce stock correctly")
    void reduceStock_success() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(laptop));
        when(productRepository.save(any())).thenReturn(laptop);

        productService.reduceStock(1L, 3);

        assertThat(laptop.getStockQuantity()).isEqualTo(7);
        verify(productRepository).save(laptop);
    }

    @Test
    @DisplayName("Should throw on insufficient stock")
    void reduceStock_insufficient() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(laptop));

        assertThatThrownBy(() -> productService.reduceStock(1L, 99))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Insufficient stock");
    }

    @Test
    @DisplayName("isInStock returns true when quantity > 0")
    void product_inStock() {
        assertThat(laptop.isInStock()).isTrue();
    }
}
