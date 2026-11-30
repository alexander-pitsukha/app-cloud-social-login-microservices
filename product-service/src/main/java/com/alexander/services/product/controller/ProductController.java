package com.alexander.services.product.controller;

import com.alexander.services.library.controller.BaseController;
import com.alexander.services.library.dto.OrderDto;
import com.alexander.services.library.dto.ProductDto;
import com.alexander.services.product.client.OrderClient;
import com.alexander.services.product.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("products")
@Slf4j
public class ProductController extends BaseController<ProductService, ProductDto> {

    private final ProductService productService;
    private final OrderClient orderClient;

    public ProductController(ProductService productService, OrderClient orderClient) {
        super(productService);
        this.productService = productService;
        this.orderClient = orderClient;
    }

    @GetMapping("category/{categoryId}")
    public ResponseEntity<List<ProductDto>> getByCategory(@PathVariable Long categoryId) {
        log.info("{} get by category id={}", productService.getEntityClassName(), categoryId);
        return ResponseEntity.ok().body(productService.findByCategory(categoryId));
    }

    @GetMapping("category/{categoryId}/with-orders")
    public ResponseEntity<List<ProductDto>> getByCategoryWithOrders(@PathVariable Long categoryId) {
        log.info("{} get by category id={} wit products", productService.getEntityClassName(), categoryId);
        List<ProductDto> productDtos = productService.findByCategory(categoryId);
        productDtos.forEach(productDto -> {
            ResponseEntity<List<OrderDto>> response = orderClient.getByProduct(productDto.getId());
            if (response.getStatusCode().is2xxSuccessful()) {
                productDto.setOrders(response.getBody());
            }
        });
        return ResponseEntity.ok().body(productDtos);
    }

    @GetMapping("{id}/with-orders")
    public ResponseEntity<ProductDto> getProductWithOrders(@PathVariable Long id) {
        log.info("{} get id={} with orders", productService.getEntityClassName(), id);
        ProductDto productDto = productService.findById(id);
        ResponseEntity<List<OrderDto>> response = orderClient.getByProduct(id);
        if (response.getStatusCode().is2xxSuccessful()) {
            productDto.setOrders(response.getBody());
        }
        return ResponseEntity.ok().body(productDto);
    }

}
