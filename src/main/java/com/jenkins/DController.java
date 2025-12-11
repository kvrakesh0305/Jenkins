package com.jenkins;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DController {
	
	
	@GetMapping(value="getData")
	public String getData() {
		return "Hi, How are you?";
	}
}


