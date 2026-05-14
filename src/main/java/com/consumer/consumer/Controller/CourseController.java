package com.consumer.consumer.Controller;

import com.consumer.consumer.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("kafka")
public class CourseController {

    @Autowired
   private CourseService courseService2;


    @GetMapping("/get-course")
    public ResponseEntity<String> getCourse(){
    String res=courseService2.getMessage();
    return new ResponseEntity<String>(res, HttpStatus.OK);
    }
}
