package com.example.smartattendance;

import java.io.IOException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class SmartattendanceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartattendanceApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowser() throws IOException {
        if (System.getProperty("os.name").startsWith("Windows")) {
            new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler",
                    "http://localhost:8080").start();
        }
    }
}