package rva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rva.models.Sud;

public interface SudRepository extends JpaRepository<Sud, Integer>{
	public abstract List<Sud> findByNazivContainingIgnoreCase(String naziv);
}