package com.danil.labs.entity;

public class DepartmentEntity {
    private Integer id;
    private String name;
    private Boolean budget;

    public DepartmentEntity() {
    }

    public DepartmentEntity(Integer id, String name, Boolean budget) {
        this.id = id;
        this.name = name;
        this.budget = budget;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Boolean isBudget() {
        return budget;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBudget(Boolean budget) {
        this.budget = budget;
    }
}
