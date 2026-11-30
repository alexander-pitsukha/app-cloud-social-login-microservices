package com.alexander.services.product.service;

import com.alexander.services.library.dto.ProductDto;
import com.alexander.services.library.exception.ResourceNotFoundException;
import com.alexander.services.library.service.ServiceImpl;
import com.alexander.services.product.entity.Product;
import com.alexander.services.product.repository.ProductRepository;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.alexander.services.library.util.AppConstants.ID;

@Service
@Transactional(readOnly = true)
public class ProductServiceImpl extends ServiceImpl<ProductRepository, Product, ProductDto> implements ProductService {

    private final ProductRepository productRepository;
    private final DefaultConversionService defaultConversionService;

    public ProductServiceImpl(ProductRepository productRepository, DefaultConversionService defaultConversionService) {
        super(productRepository, defaultConversionService, Product.class, ProductDto.class);
        this.productRepository = productRepository;
        this.defaultConversionService = defaultConversionService;
    }

    @Override
    public List<ProductDto> findByCategory(Long categoryId) {
        List<Product> products = productRepository.findByCategory(categoryId);
        return products.stream().map(product -> defaultConversionService.convert(product, ProductDto.class)).toList();
    }

    @Transactional
    @Override
    public void update(Long id, ProductDto productDto) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", ID, id));
        product.setName(productDto.getName());
        product.setVersion(productDto.getVersion());
        product.setEdition(productDto.getEdition());
        product.setDescription(productDto.getDescription());
        product.setValidFrom(productDto.getValidFrom());
        product.setCategoryId(productDto.getCategoryId());
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public String getEntityClassName() {
        return Product.class.getSimpleName();
    }

}
