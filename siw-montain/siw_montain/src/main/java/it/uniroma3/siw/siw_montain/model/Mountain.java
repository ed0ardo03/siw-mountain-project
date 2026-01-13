package it.uniroma3.siw.siw_montain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
public class Mountain {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Il nome è obbligatorio")
    private String name;

    @Column(length = 2000)
    private String description;

    private String lastSnowfallDate; 

    @Min(value = 0)
    private Integer snowAmount; 

    private String imageUrl;
    private String author;

    @ManyToOne
    private Category category;

    @OneToMany(mappedBy = "mountain", cascade = CascadeType.ALL)
    private List<Review> reviews;

    public Mountain() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLastSnowfallDate() { return lastSnowfallDate; }
    public void setLastSnowfallDate(String lastSnowfallDate) { this.lastSnowfallDate = lastSnowfallDate; }
    public Integer getSnowAmount() { return snowAmount; }
    public void setSnowAmount(Integer snowAmount) { this.snowAmount = snowAmount; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
}