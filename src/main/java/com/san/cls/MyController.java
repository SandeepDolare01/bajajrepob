package com.san.cls;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	@GetMapping("/one")
	public List<String> retList(){
		List<String> lis = new ArrayList<>();
		for(int i = 0; i<100; i++) {
			lis.add("Current number is " + i);
		}
		return lis;
	}
	
	
}
