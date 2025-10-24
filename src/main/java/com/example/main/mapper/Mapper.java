package com.example.main.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Mapper<T, U> {
    @Autowired
    ModelMapper mapper;

    public U mapToDto(T entity, Class<U> dtoClass) {
        if (entity == null) {
            return null;
        }
        return mapper.map(entity, dtoClass);
    }

    public T mapToEntity(U dto, Class<T> entityClass) {
        if (dto == null) {
            return null;
        }
        return mapper.map(dto, entityClass);
    }
}
