package com.projects.aditya.controller;

import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projects.aditya.dto.Product;
import com.projects.aditya.publisher.EventPublisher;

@RestController
@RequestMapping("/events")
public class EventController {

	
	@Autowired
	private EventPublisher eventPublisher;
	
	
	@PostMapping("/publish")
	public String publishRowObj(@RequestBody Product product) throws InterruptedException, ExecutionException { 
		return eventPublisher.publishEvent(product);
	}
}
