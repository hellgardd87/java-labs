package com.danil.labs.model;

//id,name,status,species,type,gender,origin/name,location/name,created
public class Character {
    private int id;
    private String name;
    private String status;
    private String species;
    private String type;
    private String gender;
    private String origin;
    private String location;
    private String created;


    public Character(int id, String name, String status, String species, String type, String gender, String origin, String location, String created) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.species = species;
        this.type = type;
        this.gender = gender;
        this.origin = origin;
        this.location = location;
        this.created = created;
    }

    @Override
    public String toString() {
        return "id: " + id + "\n" +
                "name: " + name + "\n" +
                "status: " + status + "\n" +
                "species: " + species + "\n" +
                "type: " + type + "\n" +
                "gender: " + gender + "\n" +
                "origin: " + origin + "\n" +
                "location: " + location + "\n" +
                "created: " + created + "\n";
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCreated(String created) {
        this.created = created;
    }
}

