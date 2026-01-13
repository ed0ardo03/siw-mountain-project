package it.uniroma3.siw.siw_montain.repository;

import org.springframework.data.repository.CrudRepository;
import it.uniroma3.siw.siw_montain.model.Review;

public interface ReviewRepository extends CrudRepository<Review, Long> {
}