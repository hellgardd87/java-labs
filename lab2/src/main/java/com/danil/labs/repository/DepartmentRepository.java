package com.danil.labs.repository;

import com.danil.labs.entity.DepartmentEntity;

import java.util.List;

public interface DepartmentRepository {
    int save(DepartmentEntity entity);
    DepartmentEntity findById(int id);
    DepartmentEntity findByField(String name);
    List<DepartmentEntity> findAll();
    boolean update(DepartmentEntity entity);
    void deleteById(int id);
}
