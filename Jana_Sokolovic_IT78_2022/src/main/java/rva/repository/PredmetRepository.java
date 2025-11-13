package rva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rva.models.Predmet;
import rva.models.Sud;

public interface PredmetRepository extends JpaRepository<Predmet, Integer>{
	public abstract List<Predmet> findByAktivanEquals(boolean aktivan);
	

	public abstract List<Predmet> findBySud(Sud sud);
}