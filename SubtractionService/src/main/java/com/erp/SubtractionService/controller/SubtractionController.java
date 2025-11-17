package com.erp.SubtractionService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.erp.SubtractionService.service.SubstractionService;

@RestController
@RequestMapping("/calc")
public class SubtractionController {
	@Autowired
	private SubstractionService subService;
	
	@GetMapping("/sub")
	public int sub(@RequestParam int a,@RequestParam int b) {
		return subService.sub(a, b);
	}

}
