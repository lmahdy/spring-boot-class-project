package tn.mahdi.lena.mahdimz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.mahdi.lena.mahdimz.Entity.ChaineRestauration;

import java.util.List;

public interface ChaineRestaurationRepository extends JpaRepository<ChaineRestauration, Long> {

	// Return a list because libelle may not be unique in the test data.
	// Service will handle empties / multiples explicitly to avoid NonUniqueResultException.
	List<ChaineRestauration> findByLibelle(String libelle);
}
