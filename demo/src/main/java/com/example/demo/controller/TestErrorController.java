package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.nio.file.AccessDeniedException;

@Controller
@RequestMapping("/test")
public class TestErrorController {

    // 1. 400 Bad Request-ის გამოწვევა
    @GetMapping("/400")
    public String trigger400() {
        throw new IllegalArgumentException("ტესტური შეცდომა: გადაცემულია არასწორი პარამეტრი!");
    }

    // 2. 403 Forbidden-ის გამოწვევა
    @GetMapping("/403")
    public String trigger403() throws AccessDeniedException {
        throw new AccessDeniedException("ტესტური შეცდომა: წვდომა აკრძალულია!");
    }

    // 3. 404 Not Found-ის გამოწვევა პროგრამულად
    @GetMapping("/404")
    public String trigger404() throws NoHandlerFoundException {
        throw new NoHandlerFoundException(null, "/test/404", null);
    }

    // 4. 405 Method Not Allowed-ის გამოწვევა
    // ყურადღება: ამ მისამართზე მხოლოდ POST მოთხოვნაა დაშვებული. 
    // თუ ბრაუზერში პირდაპირ GET-ით შეხვალთ, ავტომატურად ამოვარდება 405!
    @PostMapping("/405")
    public String trigger405() {
        return "success";
    }

    // 5. 500 Internal Server Error-ის გამოწვევა (NullPointerException)
    @GetMapping("/500")
    public String trigger500() {
        String text = null;
        return text.toUpperCase(); // გამოიწვევს NullPointerException -> 500
    }
}