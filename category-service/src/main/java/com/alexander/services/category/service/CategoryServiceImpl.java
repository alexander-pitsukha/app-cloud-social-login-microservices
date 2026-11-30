package com.alexander.services.category.service;

import com.alexander.services.category.entity.Category;
import com.alexander.services.category.repository.CategoryRepository;
import com.alexander.services.library.dto.CategoryDto;
import com.alexander.services.library.exception.ResourceNotFoundException;
import com.alexander.services.library.service.ServiceImpl;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.alexander.services.library.util.AppConstants.ID;

@Service
@Transactional(readOnly = true)
public class CategoryServiceImpl extends ServiceImpl<CategoryRepository, Category, CategoryDto> implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository, DefaultConversionService defaultConversionService) {
        super(categoryRepository, defaultConversionService, Category.class, CategoryDto.class);
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    @Override
    public void update(Long id, CategoryDto categoryDto) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category", ID, id));
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
    }

    @Override
    public String getEntityClassName() {
        return Category.class.getSimpleName();
    }

}
