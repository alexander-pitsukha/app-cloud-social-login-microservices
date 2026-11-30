package com.alexander.services.library.service;

import com.alexander.services.library.dto.AbstractLongIdentifiableDto;

import java.io.Serializable;

public interface Service<D extends AbstractLongIdentifiableDto, P, I extends Serializable> {

    P findAll(int page, int size);

    D findById(I id);

    void save(D d);

    void update(I id, D d);

    void deleteById(I id);

    String getEntityClassName();

}
