package rva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rva.models.Ucesnik;

public interface UcesnikRepository extends JpaRepository<Ucesnik, Integer>{
	public abstract List<Ucesnik> getUcesniksByPrezime(String prezime);
}