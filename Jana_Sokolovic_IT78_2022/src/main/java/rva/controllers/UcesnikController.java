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

import rva.implementation.UcesnikServiceImpl;
import rva.models.Ucesnik;

@CrossOrigin
@RestController
public class UcesnikController {

	@Autowired
	private UcesnikServiceImpl service;

		@GetMapping ("/ucesniks")
		public ResponseEntity<?> getAllUcesniks(){
			return ResponseEntity.ok(service.getAll());
		}
		
		@GetMapping ("/ucesnik/prezime/{prezime}")
		public ResponseEntity<?> getUcesniksByPrezime(@PathVariable String prezime){
			List<Ucesnik> ucesniks = service.getUcesniksByPrezime(prezime);
			if(ucesniks.isEmpty()) return new ResponseEntity<String>(String.format("No ucesniks exists with naziv : %s", prezime), HttpStatus.NOT_FOUND);
			return ResponseEntity.ok(ucesniks);
			
			
		}
		@GetMapping("/ucesnik/id/{id}")
		public ResponseEntity<?> getUcesnikById(@PathVariable int id){
			Optional<Ucesnik> ucesnik = service.findById(id);
			if(ucesnik.isEmpty())
				return new ResponseEntity<String>(String.format("Resource with id: %s does not exist", id), HttpStatus.NOT_FOUND);
			return ResponseEntity.ok(ucesnik.get());
		}
		
		
		
		@PostMapping("/ucesnik")
		public ResponseEntity<?> createUcesnik(@RequestBody Ucesnik ucesnik){
			if(service.existsById(ucesnik.getId()))
				return new ResponseEntity<String>(String.format("Entity with id: %s already exists", ucesnik.getId()), HttpStatus.CONFLICT);
			Ucesnik createdUcesnik = service.create(ucesnik);
			URI uri = URI.create("/ucesnik/id/" + createdUcesnik.getId());
			return ResponseEntity.created(uri).body(createdUcesnik);
		}
		
		@PutMapping("/ucesnik/{id}")
		public ResponseEntity<?> updateUcesnik(@PathVariable int id, @RequestBody Ucesnik ucesnik){
			Optional<Ucesnik> updatedUcesnik = service.update(ucesnik, id);
			if(updatedUcesnik.isEmpty())
				return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
			return ResponseEntity.ok(updatedUcesnik.get());
		}
		
		@DeleteMapping("/ucesnik/{id}")
		public ResponseEntity<?> deleteUcesnik(@PathVariable int id){
			if(!service.existsById(id))
				return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
			service.delete(id);
			return ResponseEntity.ok(String.format("Entity with id: %s has been deleted", id));
		}
	

	
}