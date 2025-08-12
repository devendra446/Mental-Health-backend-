package com.example.mentalhealth.controller;

import com.example.mentalhealth.dto.HelloRequest;
import com.example.mentalhealth.dto.HelloResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hello")
public class HelloController {

    @PostMapping
    public HelloResponse sayHello(@RequestBody HelloRequest request) {
        String msg = "Hello, " + request.getName() + "!";
        return new HelloResponse(msg);
    }

    @GetMapping
    public HelloResponse getHello() {
        return new HelloResponse("Hello from GET endpoint!");
    }
}
