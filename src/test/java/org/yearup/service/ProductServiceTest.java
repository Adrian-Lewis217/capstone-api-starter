package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository);
    }

    @Test
    void search_NoFilters_ReturnAllProducts() {
        // Arrange
        Product product1 = new Product(1,"game",new BigDecimal("21")
                ,1,"Amazing","games",4,false,"game.jpg");
        Product product2 = new Product(2,"next",new BigDecimal("20")
                ,1,"Small game","games",9,false,"game.jpg");
        when(productRepository.findAll()).thenReturn(List.of(product1,product2));

        // Act
        List<Product> result = productService.search(null,null,null,null);

        // Assert
        assertEquals(2,result.size());
        assertEquals(product1, result.get(0));
        assertEquals(product2, result.get(1));

        verify(productRepository).findAll();
    }

    @Test
    void update_ExistingProduct_SavesUpdatedChanges() {
        // Arrange
        Product existing = new Product(1,"game",new BigDecimal("21")
                ,1,"Amazing","games",4,false,"game.jpg");

        Product updated = new Product();

        updated.setName("New Game");
        updated.setPrice(new BigDecimal("30"));
        updated.setCategoryId(1);
        updated.setDescription("Updated Description");
        updated.setSubCategory("games");
        updated.setStock(10);
        updated.setFeatured(true);
        updated.setImageUrl("newgame.jpg");

        when(productRepository.findById(1)).thenReturn(Optional.of(existing));

        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Product result = productService.update(1,updated);

        // Assert
        assertEquals("New Game", result.getName());
        assertEquals(new BigDecimal("30"), result.getPrice());
        assertEquals(10, result.getStock());
        assertTrue(result.isFeatured());

        verify(productRepository).findById(1);
        verify(productRepository).save(existing);
    }
}