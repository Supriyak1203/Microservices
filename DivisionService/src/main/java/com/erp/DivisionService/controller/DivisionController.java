package com.erp.DivisionService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.erp.DivisionService.service.DivisionService;

@RestController
@RequestMapping("/calc")
public class DivisionController {
	
	@Autowired
	private DivisionService divService;
	
	@GetMapping("/div")
	public int div(@RequestParam int a,@RequestParam int b) {
		return divService.div(a, b);
	}

}
