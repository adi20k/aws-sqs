package com.projects.aditya.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import io.awspring.cloud.sqs.operations.SqsTemplate;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

@Configuration
public class AwsSQSConfig {

	private static Environment env;

	public AwsSQSConfig(Environment env) {
		this.env = env;
	}

	@Bean
    public SqsAsyncClient sqsAsyncClient() {
        AwsBasicCredentials creds = AwsBasicCredentials.create(
                env.getProperty("aws.accessKeyId"),
                env.getProperty("aws.secretAccessKey")
        );

        return SqsAsyncClient.builder()
                .region(Region.of(env.getProperty("aws.region", "ap-south-1"))) // default Mumbai
                .credentialsProvider(StaticCredentialsProvider.create(creds))
                .build();
    }

	@Bean
	public SqsTemplate sqsTemplate(SqsAsyncClient sqsAsyncClient) {
		return SqsTemplate.newTemplate(sqsAsyncClient);
	}

}
