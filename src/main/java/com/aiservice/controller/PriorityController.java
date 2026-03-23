package com.aiservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aiservice.model.PriorityRequest;
import com.aiservice.service.GroqService;

@RestController
@RequestMapping("/api/priority")
@CrossOrigin(origins = "*")
public class PriorityController {

    @Autowired
    private GroqService groqService;

    @PostMapping("/predict")
    public String predictPriority(@RequestBody PriorityRequest request) {
        return groqService.predictPriority(request.getTitle(), request.getDescription());
    }
}