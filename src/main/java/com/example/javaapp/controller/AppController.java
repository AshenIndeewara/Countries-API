package com.example.javaapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/app")
public class AppController {
    @GetMapping
    public ResponseEntity<?> get() {
        return new ResponseEntity<>(
                "Java Spring Application Running...!",
                HttpStatus.OK
        );
    }

    @GetMapping("/kill")
    public ResponseEntity<?> killApplication() {
        new Thread(() -> {
            try{
                Thread.sleep(1000);
                System.out.println("Killing the Application...!");
                System.exit(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
        return new ResponseEntity<>(
                "Killing the Application...!",
                HttpStatus.OK
        );
    }
}