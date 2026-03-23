
package com.example.SBRender;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot \uD83D\uDE80";
    }
}