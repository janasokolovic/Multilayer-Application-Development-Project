package rva.integrationTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;

import rva.models.Ucesnik;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

class UcesnikControllerIntegrationTest {

	@Autowired
	TestRestTemplate template;
	int getHighestId() {
		int highestId = 0;
		ResponseEntity<List<Ucesnik>> response = 
				template.exchange("/ucesniks", HttpMethod.GET, null, new ParameterizedTypeReference<List<Ucesnik>>() {});
		
		if(response.getBody().isEmpty()) return highestId;
		for(Ucesnik u: response.getBody()) {
			if(highestId < u.getId()) {
				highestId = u.getId();
			}
		}
		return highestId;
		
	}
	@Test
	@Order(1)
	void testGetAllUcesniks() {
		ResponseEntity<List<Ucesnik>> response = 
		template.exchange("/ucesniks", HttpMethod.GET, null, new ParameterizedTypeReference<List<Ucesnik>>() {});
	
		assertEquals(200, response.getStatusCode().value());
//		assertNotNull(response.getBody());
		assertTrue(!response.getBody().isEmpty());
	}
	
	
	
	@Test
	@Order(2)
	void testGetUcesnikByPrezime() {
	    String prezime = "Lukić"; 
	    
	    ResponseEntity<List<Ucesnik>> response = 
	            template.exchange("/ucesnik/prezime/" + prezime, HttpMethod.GET, null, 
	                    new ParameterizedTypeReference<List<Ucesnik>>() {});

	    assertEquals(200, response.getStatusCode().value());
	    assertNotNull(response.getBody());
	    assertTrue(!response.getBody().isEmpty());
	    assertTrue(response.getBody().stream().allMatch(u -> u.getPrezime().contains(prezime)));
	}

	
	
	
	@Test
	@Order(3)
	void testGetUcesnikById() {
		int id = 1;
		ResponseEntity<Ucesnik> response = null;
		try {
			response = 
					template.exchange("/ucesnik/id/" + id, HttpMethod.GET, null, Ucesnik.class);
			
		} catch (RestClientException e) {
			fail("No data found with primary key: " + id);
		}
		
		assertEquals(200, response.getStatusCode().value());
		assertNotNull(response.getBody());
		assertEquals(id, response.getBody().getId());
	}
	@Test
	@Order(4)
	void testCreateUcesnik() {
		Ucesnik ucesnik = new Ucesnik();
		ucesnik.setIme("POST TEST");
		ucesnik.setPrezime("Test Adresa 2025");
		
		HttpEntity<Ucesnik> entity = new HttpEntity<Ucesnik>(ucesnik);
		
		ResponseEntity<Ucesnik> response = 
				template.exchange("/ucesnik", HttpMethod.POST, entity, Ucesnik.class);
		int highestId = getHighestId();
		
		assertEquals(201, response.getStatusCode().value());
		assertNotNull(response.getHeaders().getLocation());
		assertEquals("/ucesnik/id/" + highestId, response.getHeaders().getLocation().toString());
		assertEquals(ucesnik.getIme(), response.getBody().getIme());
		assertEquals(ucesnik.getPrezime(), response.getBody().getPrezime());
		
	}
	
	@Test
	@Order(5)
	void testUpdateUcesnik() {
		Ucesnik ucesnik = new Ucesnik();
		ucesnik.setIme("PUT ime");
		ucesnik.setPrezime("PUT prezime");
		
		int highestId = getHighestId();
		HttpEntity<Ucesnik> entity = new HttpEntity<Ucesnik>(ucesnik);
		ResponseEntity<Ucesnik> response = 
				template.exchange("/ucesnik/" + highestId, HttpMethod.PUT, entity, Ucesnik.class);
		
		assertEquals(200, response.getStatusCode().value());
		assertEquals(ucesnik.getIme(), response.getBody().getIme());
		assertEquals(ucesnik.getPrezime(), response.getBody().getPrezime());
	}
	
	@Test
	@Order(6)
	void testDeleteUcesnik() {
		int highestId = getHighestId();
		ResponseEntity<String> response = 
				template.exchange("/ucesnik/" + highestId, HttpMethod.DELETE, null, String.class);
		
		assertEquals(200, response.getStatusCode().value());
		assertEquals(String.format("Entity with id: %s has been deleted", highestId), response.getBody());
		
		ResponseEntity<String> responseGet = 
				template.exchange("/ucesnik/id/" + highestId, HttpMethod.GET, null, String.class);
		
		assertEquals(404, responseGet.getStatusCode().value());
		assertEquals(String.format("Resource with id: %s does not exist", highestId), responseGet.getBody());
	}
	
	
	
	 

}