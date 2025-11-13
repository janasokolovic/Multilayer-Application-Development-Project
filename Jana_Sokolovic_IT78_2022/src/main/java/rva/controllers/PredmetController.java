package rva.controllers;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import rva.implementation.PredmetServiceImpl;
import rva.implementation.SudServiceImpl;
import rva.models.Predmet;
import rva.models.Sud;

@CrossOrigin
@RestController
public class PredmetController {
	
	@Autowired
	private PredmetServiceImpl service;
	
	@Autowired
	private SudServiceImpl sudService;
	
	@GetMapping("/predmets")
	public ResponseEntity<?> getAllPredmets(){
		return ResponseEntity.ok(service.getAll());
	}
	
	@GetMapping("/predmet/aktivan/{aktivan}")
	public ResponseEntity<?> getPredmetsByAktivno(@PathVariable boolean aktivan){
		List<Predmet> predmets = service.getPredmetsByAktivno(aktivan);
		if(predmets.isEmpty()) 
			if(aktivan) {
				return new ResponseEntity<String>(String.format("No predmets were paid"), HttpStatus.NOT_FOUND);
			}else {
				return new ResponseEntity<String>(String.format("No predmets are pending payment"), HttpStatus.NOT_FOUND);
			}
		return ResponseEntity.ok(predmets);
	}
	@GetMapping("/predmet/id/{id}")
	public ResponseEntity<?> getPredmetById(@PathVariable int id){
		Optional<Predmet> predmet = service.findById(id);
		if(predmet.isEmpty()) 
			return new ResponseEntity<String>(String.format("Resource with id: %s does not exist", id), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(predmet.get());
	}
	
	@PostMapping("/predmet")
	public ResponseEntity<?> createPredmet(@RequestBody Predmet predmet){
		if(service.existsById(predmet.getId())) 
			return new ResponseEntity<String>(String.format("Entity with id: %s already exists", predmet.getId()), HttpStatus.CONFLICT);
		Predmet createdPredmet = service.create(predmet);
		URI uri = URI.create("/predmet/id/" + createdPredmet.getId());
		return ResponseEntity.created(uri).body(createdPredmet);
	}
	
	@PutMapping("/predmet/{id}")
	public ResponseEntity<?> updatePredmet(@PathVariable int id, @RequestBody Predmet predmet){
		Optional<Predmet> updatedPredmet = service.update(predmet, id);
		if(updatedPredmet.isEmpty())
			return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(updatedPredmet.get());
	}
	
	@DeleteMapping("/predmet/{id}")
	public ResponseEntity<?> deletePredmet(@PathVariable int id){
		if(!service.existsById(id))
			return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
		service.delete(id);
		return ResponseEntity.ok(String.format("Entity with id: %s has been deleted", id));
	}
	
	@GetMapping("/predmet/sud/{foreignKey}")
	public ResponseEntity<?> getPredmetsBySud(@PathVariable int foreignKey){
		Optional<Sud> sud = sudService.findById(foreignKey);
		if(sud.isEmpty())
			return new ResponseEntity<String>(String.format("Sud with id: %s doesnt exist",foreignKey), HttpStatus.NOT_FOUND);
		List<Predmet> predmet = service.getPredmetsBySud(sud.get());
		if(predmet.isEmpty())
			return new ResponseEntity<String>(String.format("No entities with foreign key: %S",foreignKey), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(predmet);
	}
	
}