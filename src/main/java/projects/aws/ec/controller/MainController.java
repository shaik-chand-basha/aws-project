package projects.aws.ec.controller;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api")
public class MainController {
	@Autowired
	private RestClient restClient;
	
	@GetMapping("/posts")
	public ResponseEntity<Object> getPosts(){
		ArrayList list = restClient.get().uri("https://jsonplaceholder.typicode.com/posts").retrieve().body(ArrayList.class);
		return ResponseEntity.ok(list);
	}
}
