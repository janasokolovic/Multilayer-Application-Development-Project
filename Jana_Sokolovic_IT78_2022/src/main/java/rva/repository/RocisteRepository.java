package rva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rva.models.Predmet;
import rva.models.Rociste;
import rva.models.Ucesnik;


public interface RocisteRepository extends JpaRepository<Rociste, Integer>{
	
	List<Rociste> findBySudnica(String sudnica);

	public abstract List<Rociste> findByUcesnik(Ucesnik ucesnik);
	public abstract List<Rociste> findByPredmet(Predmet predmet);

}