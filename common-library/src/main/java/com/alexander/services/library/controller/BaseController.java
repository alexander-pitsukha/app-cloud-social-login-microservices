package com.alexander.services.library.controller;

import com.alexander.services.library.dto.AbstractLongIdentifiableDto;
import com.alexander.services.library.service.Service;
import com.alexander.services.library.util.ApiResponse;
import com.alexander.services.library.util.AppConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@Slf4j
public abstract class BaseController<S extends Service<D, Page<D>, Long>, D extends AbstractLongIdentifiableDto> {

    private final S service;

    @GetMapping
    public ResponseEntity<Page<D>> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
        log.info("{} get", service.getEntityClassName());
        return ResponseEntity.ok(service.findAll(page, size));
    }

    @GetMapping("{id}")
    public ResponseEntity<D> getById(@PathVariable Long id) {
        log.info("{} get: id={}", service.getEntityClassName(), id);
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> save(@RequestBody @Validated D d) {
        service.save(d);
        return ResponseEntity.ok().body(new ApiResponse(true, AppConstants.SUCCESS));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable Long id, @RequestBody @Validated D dto) {
        log.info("{} update id={}: {}", service.getEntityClassName(), id, dto);
        service.update(id, dto);
        return ResponseEntity.ok().body(new ApiResponse(true, AppConstants.SUCCESS));
    }

    @DeleteMapping("{id}")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        log.info("{} delete: id={}", service.getEntityClassName(), id);
        service.deleteById(id);
        return ResponseEntity.ok().body(new ApiResponse(true, AppConstants.SUCCESS));
    }

}
