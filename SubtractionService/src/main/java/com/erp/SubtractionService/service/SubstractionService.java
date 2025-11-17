package com.erp.SubtractionService.service;

import org.springframework.stereotype.Service;

@Service
public class SubstractionService {
	
	public int sub(int a, int b) {
        return a - b;
    }

}
