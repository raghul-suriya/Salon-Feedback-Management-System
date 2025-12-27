// FeedbackController
package com.example.springapp.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController { 
    @GetMapping("/{id}") public void get(@PathVariable Long id){} 
    }