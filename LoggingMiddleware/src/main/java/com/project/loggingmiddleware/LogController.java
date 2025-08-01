package com.project.loggingmiddleware;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
@RequestMapping("/log")
public class LogController {

    @PostMapping
    public String sendLog(@RequestBody Log logEntry) {
        try {
            LoggerMiddleware.log(logEntry);  // calling your utility class
            return "Log sent successfully!";
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return "Failed to send log: " + e.getMessage();
        }
    }
}
