package it.uniroma3.siw.siw_montain.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "category")
    private List<Mountain> mountains;

    public Category() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Mountain> getMountains() { return mountains; }
    public void setMountains(List<Mountain> mountains) { this.mountains = mountains; }
}