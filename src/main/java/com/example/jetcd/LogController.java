package com.example.jetcd;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class LogController {

    @GetMapping("/hello")
    public String helloWorld() {
        log.atInfo()
                .addKeyValue("userId", "123")
                .addKeyValue("userName", "tu hu con")
                .log("hello world");
        log.info("hello 2");
        return "Hello World";
    }

    @GetMapping("/helloMDC")
    public String helloMDC() {
        MDC.put("userId", String.valueOf(System.currentTimeMillis()));
        MDC.put("userName", "chich choe");
        log.info("hello DMC");
        return "Hello MDC";
    }
}
