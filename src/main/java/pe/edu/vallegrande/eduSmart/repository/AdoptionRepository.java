package pe.edu.vallegrande.eduSmart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.eduSmart.model.Adoption;

@Repository
public interface AdoptionRepository extends JpaRepository<Adoption, Integer> {
}
