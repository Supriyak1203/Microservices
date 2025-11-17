package com.erp.AdditionService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.erp.AdditionService.service.AdditionService;

@RequestMapping("/calc")
@RestController
public class AdditionController {
	@Autowired
    private AdditionService additionService;

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return additionService.add(a, b);
    }

}
