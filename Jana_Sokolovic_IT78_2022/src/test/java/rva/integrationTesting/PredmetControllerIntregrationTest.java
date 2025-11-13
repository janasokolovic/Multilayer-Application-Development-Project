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

import rva.models.Predmet;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

class PredmetControllerIntegrationTest {

	@Autowired
	TestRestTemplate template;
	
	int getHighestId() {
		int highestId = 0;
		ResponseEntity<List<Predmet>> response = 
				template.exchange("/predmets", HttpMethod.GET, null, new ParameterizedTypeReference<List<Predmet>>() {});
		
		if(response.getBody().isEmpty()) return highestId;
		for(Predmet a: response.getBody()) {
			if(highestId < a.getId()) {
				highestId = a.getId();
			}
		}
		return highestId;
		
	}

	@Test
	@Order(1)
	void testGetAllPredmets() {
		ResponseEntity<List<Predmet>> response = 
				template.exchange("/predmets", HttpMethod.GET, null, new ParameterizedTypeReference<List<Predmet>>() {});
		
		assertEquals(200, response.getStatusCode().value());
//		assertNotNull(response.getBody());
		assertTrue(!response.getBody().isEmpty());
	}
	
	@Test
	@Order(2)
	void testGetPredmetsByAktivno() {
		boolean placeno = true;
		ResponseEntity<List<Predmet>> response = 
				template.exchange("/predmet/aktivan/" + placeno, HttpMethod.GET, null, new ParameterizedTypeReference<List<Predmet>>() {});
		
		assertEquals(200, response.getStatusCode().value());
		assertTrue(!response.getBody().isEmpty());
		assertTrue(response.getBody().get(0).isAktivan());
	}
	
	@Test
	@Order(3)
	void testGetPredmetById() {
		int id = 1;
		ResponseEntity<Predmet> response = null;
		try {
			response = 
					template.exchange("/predmet/id/" + id, HttpMethod.GET, null, Predmet.class);
			
		} catch (RestClientException e) {
			fail("No data found with primary key: " + id);
		}
		
		assertEquals(200, response.getStatusCode().value());
		assertNotNull(response.getBody());
		assertEquals(id, response.getBody().getId());
	}
	
	@Test
	@Order(4)
	void testGetPorudzbineBySud() {
		int sudId = 1;
		ResponseEntity<List<Predmet>> response = template.exchange("/predmet/sud/" + sudId, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Predmet>>(){});
		int statusCode = response.getStatusCode().value();
		List<Predmet> predmets =  response.getBody();
		
		assertEquals(200, statusCode );
		assertNotNull(predmets.get(0));
		for(Predmet p: predmets) {
			assertTrue(p.getSud().getId() == 1);
		}
	}
	
	@Test
	@Order(5)
	void testCreatePredmet() {
		Predmet porudzbina = new Predmet();
		porudzbina.setOpis("Test");;
		porudzbina.setBrojpr("Test");
		
		HttpEntity<Predmet> entity = new HttpEntity<Predmet>(porudzbina);
		
		ResponseEntity<Predmet> response = 
				template.exchange("/predmet", HttpMethod.POST, entity, Predmet.class);
		int highestId = getHighestId();
		
		assertEquals(201, response.getStatusCode().value());
		assertNotNull(response.getHeaders().getLocation());
		assertEquals("/predmet/id/" + highestId, response.getHeaders().getLocation().toString());
		assertEquals(porudzbina.getOpis(), response.getBody().getOpis());
		assertEquals(porudzbina.getBrojpr(), response.getBody().getBrojpr());
		
	}
	
	@Test
	@Order(6)
	void testUpdatePorudzbina() {
		Predmet porudzbina = new Predmet();
		porudzbina.setOpis("Test");;
		porudzbina.setBrojpr("Test");
		
		int highestId = getHighestId();
		HttpEntity<Predmet> entity = new HttpEntity<Predmet>(porudzbina);
		ResponseEntity<Predmet> response = 
				template.exchange("/predmet/" + highestId, HttpMethod.PUT, entity, Predmet.class);
		
		assertEquals(200, response.getStatusCode().value());
		assertEquals(porudzbina.getOpis(), response.getBody().getOpis());
		assertEquals(porudzbina.getBrojpr(), response.getBody().getBrojpr());
		
	}
	
	@Test
	@Order(7)
	void testDeletePorudzbina() {
		int highestId = getHighestId();
		ResponseEntity<String> response = 
				template.exchange("/predmet/" + highestId, HttpMethod.DELETE, null, String.class);
		
		assertEquals(200, response.getStatusCode().value());
		assertEquals(String.format("Entity with id: %s has been deleted", highestId), response.getBody());
		
		ResponseEntity<String> responseGet = 
				template.exchange("/predmet/id/" + highestId, HttpMethod.GET, null, String.class);
		
		assertEquals(404, responseGet.getStatusCode().value());
		assertEquals(String.format("Resource with id: %s does not exist", highestId), responseGet.getBody());
	}


}