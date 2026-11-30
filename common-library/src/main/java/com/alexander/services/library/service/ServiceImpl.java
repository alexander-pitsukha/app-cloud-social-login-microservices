package com.alexander.services.library.service;

import com.alexander.services.library.domain.AbstractIdentifiable;
import com.alexander.services.library.dto.AbstractLongIdentifiableDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
@RequiredArgsConstructor
public abstract class ServiceImpl<R extends PagingAndSortingRepository<E, Long>, E extends AbstractIdentifiable<Long>, D extends AbstractLongIdentifiableDto> implements Service<D, Page<D>, Long> {

    private final R repository;
    private final DefaultConversionService defaultConversionService;
    private final Class<E> entityClass;
    private final Class<D> dtoClass;

    @Override
    public Page<D> findAll(int page, int size) {
        Page<E> entities = repository.findAll(page == 0 && size == 0 ? Pageable.unpaged() : PageRequest.of(page, size));
        return entities.map(entity -> defaultConversionService.convert(entity, dtoClass));
    }

    @Override
    public D findById(Long id) {
        E entity = repository.findById(id).orElseThrow();
        return defaultConversionService.convert(entity, dtoClass);
    }

    @Transactional
    @Override
    public void save(D dto) {
        E entity = defaultConversionService.convert(dto, entityClass);
        repository.save(entity);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

}
