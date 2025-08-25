package com.projects.aditya.consumer;

import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.projects.aditya.dto.Product;

import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class EventConsumer {

	
	@SqsListener("devOpQueue")
	public void consumeMessage(@Payload Product product) {
		System.out.println("Received event message: "+product);
	}
}
