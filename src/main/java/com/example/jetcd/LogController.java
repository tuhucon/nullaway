package com.example.jetcd;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//import java.util.concurrent.StructuredTaskScope;
//import java.util.concurrent.ThreadLocalRandom;
//
@RestController
@Slf4j
@AllArgsConstructor
public class LogController {

    private final TaskServcie taskServcie;

    public record User(String name, Integer age) {

    }

    @GetMapping("/hello")
    public String helloWorld() {
        log.atInfo()
                .addKeyValue("userId", "123")
                .addKeyValue("userName", "tu hu con")
                .log("hello world");
        log.info("hello 2");

        return "Hello World";

    }

    @GetMapping("helloUser")
    public User getUser() {
        return new User("tu hu con", 40);
    }

    @GetMapping("/helloMDC")
    public String helloMDC() {
        MDC.put("userId", String.valueOf(System.currentTimeMillis()));
        MDC.put("userName", "chich choe");
        log.info("hello DMC");

        return "Hello MDC";

    }

    @GetMapping("/scope")
    public String scope() throws InterruptedException{
//        try(var scope = StructuredTaskScope.open()) {
//            var task1 = scope.fork(() -> taskServcie.doTask("task1", null));
//            var task2 = scope.fork(() -> taskServcie.doTask("task2", new Task2Exception("exception from task 2")));
//            scope.join();
//
//            return task1.get() + " " + task2.get();
//        } catch (StructuredTaskScope.FailedException ex) {
//            log.error("Loi xay ra: " + ex.getMessage(), ex.getCause());
//        }
//        log.info("scope controller done");
        return "ERROR";
    }

    @GetMapping("/value")
    public String value() {
//        var i = ThreadLocalRandom.current().nextInt(1, 100);
//        ScopedValue.where(TuhuconScopeRequest.TUHUCON, "tuhucon-" + i)
//                .run(() -> {
//                    log.info("{}", TuhuconScopeRequest.TUHUCON.get());
//                });
        return "xxx";
    }
}
