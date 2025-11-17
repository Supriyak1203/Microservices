package com.erp.MultiplicatiojService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.erp.MultiplicatiojService.service.MultiplicationService;

@RestController
@RequestMapping("/calc")
public class MultiplicationController {
	
	@Autowired
	private MultiplicationService multiService;
	
	@GetMapping("/multi")
	public int multi(@RequestParam int a, @RequestParam int b) {
		return multiService.multi(a,b);
	}

}
