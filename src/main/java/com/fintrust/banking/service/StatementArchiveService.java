package com.fintrust.banking.service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.sqs.AmazonSQS;
import com.fintrust.banking.entity.PaymentBatch;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StatementArchiveService {
    private final AmazonS3 s3Client;
    private final AmazonSQS sqsClient;

    @Value("${aws.s3.bucket}")
    private String statementBucket;

    @Value("${aws.sqs.queue-url}")
    private String queueUrl;

    @Value("${statement.archive.callback.url}")
    private String callbackUrl;

    public StatementArchiveService(AmazonS3 s3Client, AmazonSQS sqsClient) {
        this.s3Client = s3Client;
        this.sqsClient = sqsClient;
    }

    public void archiveBatchStatement(PaymentBatch batch) {
        String key = "payment-batches/" + batch.getId() + "/statement.txt";
        s3Client.putObject(statementBucket, key, "legacy statement for batch " + batch.getId());
        sqsClient.sendMessage(queueUrl, key);
        new RestTemplate().postForObject(callbackUrl + "?batchId=" + batch.getId(), null, String.class);
    }
}
