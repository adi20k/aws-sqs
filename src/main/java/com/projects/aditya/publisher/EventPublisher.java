package com.projects.aditya.publisher;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.projects.aditya.dto.Product;

import io.awspring.cloud.sqs.operations.SendResult;
import io.awspring.cloud.sqs.operations.SqsTemplate;

@Component
public class EventPublisher {
	private final SqsTemplate sqsTemplate;
	private final String queueUrl;

// Constructor injection is cleaner
	public EventPublisher(SqsTemplate sqsTemplate, Environment env) {
		this.sqsTemplate = sqsTemplate;
		this.queueUrl = env.getProperty("spring.cloud.aws.sqs.endpoint");
	}

	public String publishEvent(Product product) throws InterruptedException, ExecutionException {
		CompletableFuture<SendResult<Product>> future = sqsTemplate.sendAsync(queueUrl, product);

		return "Message submitted to queue with ID " + future.get().messageId();
	}
}
