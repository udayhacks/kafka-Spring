package com.example.kafka_java.controller;


import com.example.kafka_java.entities.Customer;

import com.example.kafka_java.service.KafkaMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("kafka-message")
public class EventController {
    @Autowired
    private KafkaMessagePublisher kafkaMessagePublisher;
    @GetMapping("/publish/{message}")
    public ResponseEntity<?> publishMessage(@PathVariable String message) {

        try{
            for ( int i = 0; i < 1000;i++) {
                kafkaMessagePublisher.sendMessage(i + " " + message);
            }
                return ResponseEntity.ok("message published");

        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }

    }
    @PostMapping("/publis/customer")
    public ResponseEntity<?> publishMessage(@RequestBody Customer custumer) {

        try{
            for ( int i = 0; i < 1000;i++) {
                kafkaMessagePublisher.sendCustomer(custumer);
            }
            return ResponseEntity.ok(" customer data sent");

        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }

    }





}
