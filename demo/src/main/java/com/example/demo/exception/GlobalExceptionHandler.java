package com.example.demo.exception;

import java.nio.file.AccessDeniedException;

import org.springframework.ui.Model;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    // 1. 400 Bad Request (არასწორი მონაცემები / ცუდი მოთხოვნა)
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleBadRequest(IllegalArgumentException ex, HttpServletRequest request, Model model) {
        model.addAttribute("errorCode", 400);
        model.addAttribute("errorTitle", "ცუდი მოთხოვნა (Bad Request)");
        model.addAttribute("errorMessage", "სერვერმა ვერ გაიგო ან ვერ დაამუშავა მოთხოვნა არასწორი სინტაქსის ან არასწორი მონაცემების გამო");
        model.addAttribute("path", request.getRequestURI());
        return "error-page"; // შეგიძლიათ მიუთითოთ ცალკე გვერდიც, მაგ: "error-400"
    }

    // 2. 403 Forbidden (წვდომა აკრძალულია)
    @ExceptionHandler(AccessDeniedException.class)
    public String handleForbidden(AccessDeniedException ex, HttpServletRequest request, Model model) {
        model.addAttribute("errorCode", 403);
        model.addAttribute("errorTitle", "წვდომა აკრძალულია (Forbidden)");
        model.addAttribute("errorMessage", "თქვენ არ გაქვთ ამ გვერდზე შესვლის უფლება.");
        model.addAttribute("path", request.getRequestURI());
        return "error-page";
    }

    // 3. 404 Not Found (გვერდი ან რესურსი ვერ მოიძებნა)
    // *მნიშვნელოვანია: რომ ეს დაიჭიროს, application.properties-ში უნდა გქონდეთ ჩართული throw-exception-if-no-handler-found=true
    @ExceptionHandler(NoHandlerFoundException.class)
    public String handleNotFound(NoHandlerFoundException ex, HttpServletRequest request, Model model) {
        model.addAttribute("errorCode", 404);
        model.addAttribute("errorTitle", "გვერდი ვერ მოიძებნა (Not Found)");
        model.addAttribute("errorMessage", "მოთხოვნილი მისამართი არ არსებობს: " + ex.getRequestURL());
        model.addAttribute("path", request.getRequestURI());
        return "error-page";
    }

    // 4. 405 Method Not Allowed (არასწორი HTTP მეთოდი - მაგ: POST-ის მაგივრად GET)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public String handleMethodNotSupported(HttpRequestMethodNotSupportedException ex, Model model) {
        model.addAttribute("errorCode", 405);
        model.addAttribute("errorTitle", "მეთოდი დაუშვებელია");
        model.addAttribute("errorMessage", "მოთხოვნის მეთოდი არ არის მხარდაჭერილი ამ გვერდისთვის.");
        return "error-page";
    }

    // 5. 500 Internal Server Error (სერვერის მოულოდნელი შეცდომა)
    // ყურადღება: ეს იჭერს ყველაფერს, რაც ზემოთ არ მოხვდა (მაგ: NullPointerException, Database error და ა.შ.)
    @ExceptionHandler(Exception.class)
    public String handleInternalServerError(Exception ex, HttpServletRequest request, Model model) {
        model.addAttribute("errorCode", 500);
        model.addAttribute("errorTitle", "სერვერის შეცდომა (Internal Server Error)");
        model.addAttribute("errorMessage", "სერვერზე მოხდა მოულოდნელი ტექნიკური შეცდომა: " + ex.getMessage());
        model.addAttribute("path", request.getRequestURI());
        return "error-page";
    }
   
}