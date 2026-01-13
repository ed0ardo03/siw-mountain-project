package it.uniroma3.siw.siw_montain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String evaluator; // Chi scrive la recensione
    
    @Min(1) @Max(5)
    private Integer rating;
    
    private String comment;

    @ManyToOne
    private Mountain mountain; // Collegamento alla montagna

    // Set e Get
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEvaluator() { return evaluator; }
    public void setEvaluator(String evaluator) { this.evaluator = evaluator; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Mountain getMountain() { return mountain; }
    public void setMountain(Mountain mountain) { this.mountain = mountain; }
}