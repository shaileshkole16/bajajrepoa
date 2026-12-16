package com.sa.clsi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

public class MyController {

	@GetMapping("/first")
	public List<String> retList(){
		List<String> lia = new ArrayList<>();
		for(int i = 0 ; i < 101 ; i++) {
			
		lia.add(i + " = " +Math.sqrt(i));
		}
		return lia;
		
		
	}
	
	
}
