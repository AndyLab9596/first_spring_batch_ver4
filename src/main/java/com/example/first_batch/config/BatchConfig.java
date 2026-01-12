package com.example.first_batch.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;

@Configuration
// @EnableBatchProcessing
public class BatchConfig {
    // Spring Boot 3 + Batch 5:
    // JobRepository & TransactionManager được auto-config
}
