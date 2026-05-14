package com.producer.producredemo1.Service;

import com.producer.producredemo1.Model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    @Autowired
    KafkaTemplate<String, Course> kafkaTemplate;


    public  String sendMessage(Course course){
        kafkaTemplate.send("MyNewTopic","course",course);
        return "Course Message Sent To Kafka Server";
    }

}
