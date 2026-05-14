package com.consumer.consumer.Service;

import com.consumer.consumer.Model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private final List<Course> receivedCourses = new ArrayList<>();

    @KafkaListener(topics = "MyNewTopic", groupId = "vamsi-group")
    public void consume(Course course) {
        System.out.println("Message Received: " + course);
        receivedCourses.add(course);
    }

    public String getMessage() {
        if (receivedCourses.isEmpty()) {
            return "No message received yet";
        }
        StringBuilder sb = new StringBuilder();
        for (Course c : receivedCourses) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}
