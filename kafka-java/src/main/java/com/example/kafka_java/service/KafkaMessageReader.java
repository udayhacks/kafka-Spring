package com.example.kafka_java.service;

import com.example.kafka_java.entities.Customer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageReader {
        Logger logger = LoggerFactory.getLogger(KafkaMessageReader.class);

//        @KafkaListener(topics = "javakafka")
//        public void consumeMessage1(String message) {
//            logger.info("consume message 1: " + message);
//            System.out.println(message);
//        }
//    @KafkaListener(topics = "javakafka")
//    public void consumeMessage2(String message) {
//        logger.info("consume message 2 : " + message);
//        System.out.println(message);
//    }
//    @KafkaListener(topics = "javakafka")
//    public void consumeMessage3(String message) {
//        logger.info("consume message 3: " + message);
//        System.out.println(message);
//    }
//    @KafkaListener(topics = "javakafka")
//    public void consumeMessage4(String message) {
//        logger.info("consume message 4: " + message);
//        System.out.println(message);
//    }

    @KafkaListener(topics = "javakafkaCostumer")
    public void consumeMessage5(Customer message) {
        logger.info("consume message 5: " + message);
        System.out.println(message);
    }
    @KafkaListener(topics = "javakafkaCostumer")
    public void consumeMessage6(Customer message) {
        logger.info("consume message 6: " + message);
        System.out.println(message);
    }






}
