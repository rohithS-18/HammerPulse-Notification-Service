package com.hammerpulse.notification.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class Notify {
    @GetMapping("/test")
    public ResponseEntity<String> testNotification(){
        return  ResponseEntity.ok("Hi There!");
    }
}
