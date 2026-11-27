package com.danil.labs.service;

import com.danil.labs.entity.DepartmentEntity;
import com.danil.labs.exception.DepartmentNotFoundException;
import com.danil.labs.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public int save(String name, Boolean budget) {
        validateDepartment(name, budget);
        return repository.save(new DepartmentEntity(null, name, budget));
    }

    @Override
    public DepartmentEntity findById(int id) {
        DepartmentEntity entity = repository.findById(id);
        if (entity == null) {
            throw new DepartmentNotFoundException("Отдела с id="+ id + " не существует");
        }
        return entity;
    }

    @Override
    public DepartmentEntity findByName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя отдела не должно быть пустым");
        }
        DepartmentEntity entity = repository.findByName(name);
        if (entity == null) {
            throw new DepartmentNotFoundException("Отдела с name=" + name + " не существует");
        }
        return entity;
    }

    @Override
    public List<DepartmentEntity> findAll() {
        return repository.findAll();
    }

    @Override
    public void update(DepartmentEntity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("entity == null");
        }
        if (entity.getId() == null) {
            throw new IllegalArgumentException("id==null");
        }
        validateDepartment(entity.getName(), entity.isBudget());
        findById(entity.getId());
        repository.update(entity);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    private void validateDepartment(String name, Boolean budget) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя подразделения не должно быть пустым");
        }
        if (name.length() > 225) {
            throw new IllegalArgumentException("Имя подразделения не может привышать 225 символов");
        }
        if (budget == null) {
            throw new IllegalArgumentException("Признак бюджетности должен быть обязательно определен");
        }
    }
}
