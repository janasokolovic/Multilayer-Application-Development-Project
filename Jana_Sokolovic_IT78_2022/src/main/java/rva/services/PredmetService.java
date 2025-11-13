package rva.services;

import java.util.List;

import org.springframework.stereotype.Service;

import rva.models.Predmet;
import rva.models.Sud;

@Service
public interface PredmetService extends CrudService<Predmet>{
	List<Predmet> getPredmetsByAktivno (boolean aktivan);
	
	List<Predmet> getPredmetsBySud (Sud sud);
}