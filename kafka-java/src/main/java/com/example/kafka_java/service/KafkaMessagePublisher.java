package com.example.kafka_java.service;


import com.example.kafka_java.entities.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaMessagePublisher {
    @Autowired
    private  KafkaTemplate<String, Object> kafkaTemplate;
    private  KafkaTemplate<String, Customer> kafkaTemplate1;

    public  void sendMessage(String message) {

        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send("javakafkaCostumer", message);
        future.whenComplete((r, e) -> {
            if (e == null) {
                System.out.println("Send message :-> "+message+" success "+ r.getRecordMetadata().offset());
            }else{
                System.out.println("Send message  failed "+message+e.getMessage());
            }
        });

    }
    public  void sendCustomer( Customer message) {


        CompletableFuture<SendResult<String, Customer>> future = kafkaTemplate1.send("javakafka", message);
        future.whenComplete((r, e) -> {
            if (e == null) {
                System.out.println("Send message :-> "+message+" success "+ r.getRecordMetadata().offset());
            }else{
                System.out.println("Send message  failed "+message+e.getMessage());
            }
        });

    }






}
