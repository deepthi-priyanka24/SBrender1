
package com.example.SBRender;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "https://render-frontend-s3eu.onrender.com")
@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot \uD83D\uDE80";
    }
}
//Available at your primary URL https://render-backend-gdip.onrender.com
