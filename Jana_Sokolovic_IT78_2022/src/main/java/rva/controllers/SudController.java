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

import rva.implementation.SudServiceImpl;
import rva.models.Sud;

@CrossOrigin
@RestController
public class SudController {
	
	@Autowired
	private SudServiceImpl service;

	@GetMapping ("/suds")
	public ResponseEntity<?> getAllSuds(){
		return ResponseEntity.ok(service.getAll());
	}
	
	@GetMapping ("/sud/naziv/{naziv}")
	public ResponseEntity<?> getSudsByNaziv(@PathVariable String naziv){
		List<Sud> suds = service.getSudsByNaziv(naziv);
		if(suds.isEmpty()) return new ResponseEntity<String>(String.format("No suds exists with naziv : %s", naziv), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(suds);
		
	}
	@GetMapping("/sud/id/{id}")
	public ResponseEntity<?> getSudById(@PathVariable int id){
		Optional<Sud> sud = service.findById(id);
		if(sud.isEmpty())
			return new ResponseEntity<String>(String.format("Resource with id: %s does not exist", id), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(sud.get());
	}
	
	
	
	@PostMapping("/sud")
	public ResponseEntity<?> createSud(@RequestBody Sud sud){
		if(service.existsById(sud.getId()))
			return new ResponseEntity<String>(String.format("Entity with id: %s already exists", sud.getId()), HttpStatus.CONFLICT);
		Sud createdSud = service.create(sud);
		URI uri = URI.create("/sud/id/" + createdSud.getId());
		return ResponseEntity.created(uri).body(createdSud);
	}
	
	@PutMapping("/sud/{id}")
	public ResponseEntity<?> updateSud(@PathVariable int id, @RequestBody Sud sud){
		Optional<Sud> updatedSud = service.update(sud, id);
		if(updatedSud.isEmpty())
			return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(updatedSud.get());
	}
	
	@DeleteMapping("/sud/{id}")
	public ResponseEntity<?> deleteSud(@PathVariable int id){
		if(!service.existsById(id))
			return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
		service.delete(id);
		return ResponseEntity.ok(String.format("Entity with id: %s has been deleted", id));
	}
}