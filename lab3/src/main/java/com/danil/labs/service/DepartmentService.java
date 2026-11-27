package com.danil.labs.service;

import com.danil.labs.entity.DepartmentEntity;

import java.util.List;

public interface DepartmentService {
    // Create (возвращает id созданной записи)
    int save(String name, Boolean budget);

    // Read (бросает исключение, если запись не найдена)
    DepartmentEntity findById(int id);

    // Read (бросает исключение, если запись не найдена)
    DepartmentEntity findByName(String field);

    List<DepartmentEntity> findAll();

    // Update (используйте id для поиска сущности и бросайте исключение, если запись не найдена)
    void update(DepartmentEntity entity);

    // Delete
    void deleteById(int id);
}
