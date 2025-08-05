package com.cjc.app;

import java.awt.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.cjc.app.model.Product;
//51project=========42project
@SpringBootApplication
public class Application {

	@Bean
	public RestTemplate template() {
		return new RestTemplate();
	}
	
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
     
		RestTemplate restTemplate = context.getBean(RestTemplate.class);

		String GET_ALL_DATA="http://localhost:9090/api/v1/products";
        String GET_SINGLE_DATA="http://localhost:9090/api/v1/products/{id}";
		//fetchAllDataString(GET_ALL_DATA, restTemplate);
		//fetchAllData(GET_ALL_DATA, restTemplate);
		//fetchSingleDataObject(restTemplate, GET_SINGLE_DATA);
        
       // getSingleDataEntity(restTemplate, GET_SINGLE_DATA);
	
        String DELETE_DATA="http://localhost:9090/api/v1/products/{id}";
      // deleteData(restTemplate, DELETE_DATA);
        
      //  getSingleDataUriVariables(restTemplate, GET_SINGLE_DATA);
	
        String POST_DATA="http://localhost:9090/api/v1/products";
        Product pr=new Product();
        pr.setName("Chess");
        pr.setPrice(500.0);
        pr.setColor("Black_Brown");
        pr.setCategory("Sports");
        
        ResponseEntity<Product> entity = restTemplate.postForEntity(POST_DATA, pr, Product.class);
          System.out.println(entity.getBody());
          System.out.println(entity.getStatusCodeValue());
          System.out.println(entity.getStatusCode());
	}

	private static void getSingleDataUriVariables(RestTemplate restTemplate, String GET_SINGLE_DATA) {
		Map<String, Integer> uriVariables=new HashMap<String, Integer>();
        uriVariables.put("id", 4);
        Product product = restTemplate.getForObject(GET_SINGLE_DATA, Product.class, uriVariables);
        
        System.out.println(product);
	}

	private static void deleteData(RestTemplate restTemplate, String DELETE_DATA) {
		// restTemplate.delete(DELETE_DATA);
		    Map<String, Integer> uriVariables=new HashMap<String, Integer>();
		    uriVariables.put("id", 3);
		    restTemplate.delete(DELETE_DATA,uriVariables );
	}

	private static void getSingleDataEntity(RestTemplate restTemplate, String GET_SINGLE_DATA) {
		ResponseEntity<Product> entity = restTemplate.getForEntity(GET_SINGLE_DATA, Product.class);
        System.out.println(entity.getBody());
        System.out.println(entity.getStatusCode());
        System.out.println(entity.getStatusCodeValue());
	}

	private static void fetchSingleDataObject(RestTemplate restTemplate, String GET_SINGLE_DATA) {
		Product product = restTemplate.getForObject(GET_SINGLE_DATA, Product.class);
		
		System.out.println(product);
	}

	private static void fetchAllDataString(String url, RestTemplate restTemplate) {
		//String Format
			      String string = restTemplate.getForObject(url, String.class);
	System.out.println(string);
	}

	private static void fetchAllData(String url, RestTemplate restTemplate) {
		Product[] pr = restTemplate.getForObject(url, Product[].class);
		
		for(Product pro:pr) {
			System.out.println(pro);
			System.out.println("*********************");
		}
	}
	

}
