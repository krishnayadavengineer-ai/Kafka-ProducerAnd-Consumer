package com.producer.producredemo1.Controller;

import com.producer.producredemo1.Model.Course;
import com.producer.producredemo1.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class CourseController {

@Autowired
private CourseService courseService;

@PostMapping("/add-course")
    public ResponseEntity<String> addCourse(@RequestBody Course course){
String res=courseService.sendMessage(course);
return new ResponseEntity<String>(res, HttpStatus.OK);
    }

}
