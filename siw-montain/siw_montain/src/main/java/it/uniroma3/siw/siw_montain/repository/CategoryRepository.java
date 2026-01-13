package it.uniroma3.siw.siw_montain.repository;

import org.springframework.data.repository.CrudRepository;
import it.uniroma3.siw.siw_montain.model.Category;

public interface CategoryRepository extends CrudRepository<Category, Long> {
}
