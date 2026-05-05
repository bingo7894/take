package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/initials")
public class Vibe3Controller {

    @PostMapping
    public ResponseEntity<String> initials(@RequestParam String word){
        String[] array = word.split(" ");
        String result = array[0].substring(1) + array[1].substring(1);
        return ResponseEntity.ok(result);
    }

}
