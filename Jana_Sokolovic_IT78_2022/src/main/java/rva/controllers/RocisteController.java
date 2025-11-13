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
import rva.implementation.RocisteServiceImpl;
import rva.implementation.UcesnikServiceImpl;
import rva.models.Predmet;
import rva.models.Rociste;
import rva.models.Ucesnik;

@CrossOrigin
@RestController
public class RocisteController {
	@Autowired
	private RocisteServiceImpl service;
	
	@Autowired
	private UcesnikServiceImpl ucesnikService;
	
	@Autowired
	private PredmetServiceImpl predmetService;
	
	@GetMapping("/rocistes")
	public ResponseEntity<?> getAllRocistes(){
		return ResponseEntity.ok(service.getAll());
	}
	
	@GetMapping("/rociste/sudnica/{sudnica}")
	public ResponseEntity<?> getRocistesBySudnica(@PathVariable String sudnica) {
	    List<Rociste> rocistes = service.getRocistesBySudnica(sudnica);
	    if (rocistes.isEmpty()) {
	        return new ResponseEntity<String>(
	                String.format("No rocistes found for sudnica: %s", sudnica),
	                HttpStatus.NOT_FOUND
	        );
	    }
	    return ResponseEntity.ok(rocistes);
	}

	
	
	@GetMapping("/rociste/id/{id}")
	public ResponseEntity<?> getRocistesById(@PathVariable int id){
		Optional<Rociste> rociste = service.findById(id);
		if(rociste.isEmpty()) 
			return new ResponseEntity<String>(String.format("Resource with id: %s does not exist", id), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(rociste.get());
	}
	
	
	@PostMapping("/rociste")
	public ResponseEntity<?> createRociste(@RequestBody Rociste rociste){
		if(service.existsById(rociste.getId())) 
			return new ResponseEntity<String>(String.format("Entity with id: %s already exists", rociste.getId()), HttpStatus.CONFLICT);
		Rociste createdRociste = service.create(rociste);
		URI uri = URI.create("/rocistes/id/" + createdRociste.getId());
		return ResponseEntity.created(uri).body(createdRociste);
	}
	
	@PutMapping("/rociste/{id}")
	public ResponseEntity<?> updateRociste(@PathVariable int id, @RequestBody Rociste rociste){
		Optional<Rociste> updatedRociste = service.update(rociste, id);
		if(updatedRociste.isEmpty())
			return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(updatedRociste.get());
	}
	
	@DeleteMapping("/rociste/{id}")
	public ResponseEntity<?> deleteRociste(@PathVariable int id){
		if(!service.existsById(id))
			return new ResponseEntity<String>(String.format("Entity with id: %s doesnt exist", id), HttpStatus.NOT_FOUND);
		service.delete(id);
		return ResponseEntity.ok(String.format("Entity with id: %s has been deleted", id));
	}
	
	@GetMapping("/rociste/ucesnik/{foreignKey}")
	public ResponseEntity<?> getRocistesByUcesnik(@PathVariable int foreignKey){
		Optional<Ucesnik> ucesnik = ucesnikService.findById(foreignKey);
		if(ucesnik.isEmpty())
			return new ResponseEntity<String>(String.format("Ucesnik with id: %s doesnt exist",foreignKey),HttpStatus.NOT_FOUND);
		List<Rociste> rociste = service.getRocistesByUcesnik(ucesnik.get());
		if(rociste.isEmpty())
			return new ResponseEntity<String>(String.format("No entities with foreign key: %S",foreignKey), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(rociste);
	}
	
	@GetMapping("/rociste/predmet/{foreignKey}")
	public ResponseEntity<?> getRocistesByPredmet(@PathVariable int foreignKey){
		Optional<Predmet> predmet = predmetService.findById(foreignKey);
		if(predmet.isEmpty())
			return new ResponseEntity<String>(String.format("Predmet with id: %s doesnt exist",foreignKey), HttpStatus.NOT_FOUND);
		List<Rociste> rociste = service.getRocistesByPredmet(predmet.get());
		if(rociste.isEmpty())
			return new ResponseEntity<String>(String.format("No entities with foreign key: %S",foreignKey), HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(rociste);
	}
}