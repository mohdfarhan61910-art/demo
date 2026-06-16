package com.example.demo;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")   
@RestController
public class FormController {

    @PostMapping("/api/submit")
    public String handleFormSubmit(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message) {

        System.out.println("========================================");
        System.out.println("NEW CONTACT SUBMISSION");
        System.out.println("========================================");
        System.out.println("User Name : " + name);
        System.out.println("User Email: " + email);
        System.out.println("Message   : " + message);
        System.out.println("========================================");

        return "<h3>Thank you, " + name + "! Your response has been received.</h3>";
    }
}
