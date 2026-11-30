package com.alexander.services.category.controller;

import com.alexander.services.category.client.ProductClient;
import com.alexander.services.category.service.CategoryService;
import com.alexander.services.library.controller.BaseController;
import com.alexander.services.library.dto.CategoryDto;
import com.alexander.services.library.dto.ProductDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("categories")
@Slf4j
public class CategoryController extends BaseController<CategoryService, CategoryDto> {

    private final CategoryService categoryService;
    private final ProductClient productClient;

    public CategoryController(CategoryService categoryService, ProductClient productClient) {
        super(categoryService);
        this.categoryService = categoryService;
        this.productClient = productClient;
    }

    @GetMapping("{id}/with-products")
    public ResponseEntity<CategoryDto> getCategoryWithProducts(@PathVariable Long id) {
        log.info("{} get id=: {} with products", categoryService.getEntityClassName(), id);
        CategoryDto categoryDto = categoryService.findById(id);
        ResponseEntity<List<ProductDto>> response = productClient.getByCategory(id);
        if (response.getStatusCode().is2xxSuccessful()) {
            categoryDto.setProducts(response.getBody());
        }
        return ResponseEntity.ok().body(categoryDto);
    }

    @GetMapping("{id}/with-products-and-orders")
    public ResponseEntity<CategoryDto> getCategoryWithProductsAndOrders(@PathVariable Long id) {
        log.info("{} get id=: {} with products and orders", categoryService.getEntityClassName(), id);
        CategoryDto categoryDto = categoryService.findById(id);
        ResponseEntity<List<ProductDto>> response = productClient.getByCategoryWithOrders(id);
        if (response.getStatusCode().is2xxSuccessful()) {
            categoryDto.setProducts(response.getBody());
        }
        return ResponseEntity.ok().body(categoryDto);
    }

}
