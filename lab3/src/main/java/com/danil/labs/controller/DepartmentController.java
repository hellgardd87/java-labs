package com.danil.labs.controller;

import com.danil.labs.dto.DepartmentRequest;
import com.danil.labs.entity.DepartmentEntity;
import com.danil.labs.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public int save(@RequestBody DepartmentRequest request) {
        return service.save(request.name(), request.budget());
    }

    @GetMapping("/{id}")
    public DepartmentEntity findById(@PathVariable("id") int id) {
        return service.findById(id);
    }

    @GetMapping("/search")
    public DepartmentEntity findByName(@RequestParam("name") String name) {
        return service.findByName(name);
    }

    @GetMapping
    public List<DepartmentEntity> findAll() {
        return service.findAll();
    }

    @PutMapping("/update")
    public void update(@RequestBody DepartmentEntity entity) {
        service.update(entity);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") int id) {
        service.deleteById(id);
    }
}