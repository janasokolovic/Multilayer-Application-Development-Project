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

import rva.models.Rociste;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class RocisteControllerIntegrationTest {

	@Autowired
	TestRestTemplate template;
	
	int getHighestId() {
		int highestId = 0;
		ResponseEntity<List<Rociste>> response = 
				template.exchange("/rocistes", HttpMethod.GET, null, new ParameterizedTypeReference<List<Rociste>>() {});
		
		if(response.getBody().isEmpty()) return highestId;
		for(Rociste a: response.getBody()) {
			if(highestId < a.getId()) {
				highestId = a.getId();
			}
		}
		return highestId;
		
	}
	
	@Test
	@Order(1)
	void testGetAllRocistes() {
		ResponseEntity<List<Rociste>> response =
				 template.exchange("/rocistes", HttpMethod.GET, null, new ParameterizedTypeReference<List<Rociste>> () {});
		
		assertEquals(200, response.getStatusCode().value());
		//assertNotNull(response.getBody());
		assertTrue(!response.getBody().isEmpty());
	}
	
	@Test
	@Order(2)
	void testGetRocistesBySudnica() {
	    String sudnica = "Sudnica 1";
	    
	    ResponseEntity<List<Rociste>> response =
	            template.exchange("/rociste/sudnica/" + sudnica,
	                    HttpMethod.GET,
	                    null,
	                    new ParameterizedTypeReference<List<Rociste>>() {});

	    assertEquals(200, response.getStatusCode().value());
	    assertNotNull(response.getBody());
	    for (Rociste r : response.getBody()) {
	        assertEquals(sudnica, r.getSudnica());
	    }
	}

	
	@Test
	@Order(3)
	void testRocisteById() {
		int id = 1;
		ResponseEntity<Rociste> response = null;
		try {
			response = 
					template.exchange("/rociste/id/" + id, HttpMethod.GET, null, Rociste.class);
			
		} catch (RestClientException e) {
			fail("No data found with primary key: " + id);
		}
		
		assertEquals(200, response.getStatusCode().value());
		assertNotNull(response.getBody());
		assertEquals(id, response.getBody().getId());
	}
	
	@Test
	@Order(4)
	void testGetRocistesByUcesnik() {
		int ucesnikId = 1;
		ResponseEntity<List<Rociste>> response = template.exchange("/rociste/ucesnik/" + ucesnikId, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Rociste>>(){});
		int statusCode = response.getStatusCode().value();
		List<Rociste> rocistes =  response.getBody();
		
		assertEquals(200, statusCode );
		assertNotNull(rocistes.get(0));
		for(Rociste p: rocistes) {
			assertTrue(p.getUcesnik().getId() == 1);
		}
	}
	
	@Test
	@Order(5)
	void testGetRocistesByPredmet() {
		int predmetId = 1;
		ResponseEntity<List<Rociste>> response = template.exchange("/rociste/predmet/" + predmetId, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Rociste>>(){});
		int statusCode = response.getStatusCode().value();
		List<Rociste> rocistes =  response.getBody();
		
		assertEquals(200, statusCode );
		assertNotNull(rocistes.get(0));
		for(Rociste p: rocistes) {
			assertTrue(p.getPredmet().getId() == 1);
		}
	}
	
	@Test
	@Order(6)
	void testCreateRociste() {
		Rociste rociste = new Rociste();
		rociste.setSudnica("Test");
		
		HttpEntity<Rociste> entity = new HttpEntity<Rociste>(rociste);
		
		ResponseEntity<Rociste> response = 
				template.exchange("/rociste", HttpMethod.POST, entity, Rociste.class);
		int highestId = getHighestId();
		
		assertEquals(201, response.getStatusCode().value());
		assertNotNull(response.getHeaders().getLocation());
		assertEquals("/rocistes/id/" + highestId, response.getHeaders().getLocation().toString());
		assertEquals(rociste.getSudnica(), response.getBody().getSudnica());
		
	}
	
	@Test
	@Order(7)
	void testUpdateRociste() {
		Rociste rociste = new Rociste();
		 rociste.setSudnica("Test");
		
		int highestId = getHighestId();
		HttpEntity<Rociste> entity = new HttpEntity<Rociste>(rociste);
		ResponseEntity<Rociste> response = 
				template.exchange("/rociste/" + highestId, HttpMethod.PUT, entity, Rociste.class);
		
		assertEquals(200, response.getStatusCode().value());
		assertEquals(rociste.getSudnica(), response.getBody().getSudnica());
		
	}
	
	@Test
	@Order(8)
	void testDeleteRociste() {
		int highestId = getHighestId();
		ResponseEntity<String> response = 
				template.exchange("/rociste/" + highestId, HttpMethod.DELETE, null, String.class);
		
		assertEquals(200, response.getStatusCode().value());
		assertEquals(String.format("Entity with id: %s has been deleted", highestId), response.getBody());
		
		ResponseEntity<String> responseGet = 
				template.exchange("/rociste/id/" + highestId, HttpMethod.GET, null, String.class);
		
		assertEquals(404, responseGet.getStatusCode().value());
		assertEquals(String.format("Resource with id: %s does not exist", highestId), responseGet.getBody());
	}
	
	
}