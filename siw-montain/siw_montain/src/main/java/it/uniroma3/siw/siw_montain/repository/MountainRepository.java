package it.uniroma3.siw.siw_montain.repository;

import org.springframework.data.repository.CrudRepository;
import it.uniroma3.siw.siw_montain.model.Mountain;
import org.springframework.stereotype.Repository;

@Repository
public interface MountainRepository extends CrudRepository<Mountain, Long> {
}