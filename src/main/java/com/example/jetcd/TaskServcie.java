package com.example.jetcd;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
@Slf4j
public class TaskServcie {

    public String doTask(String taskName, RuntimeException ex) throws InterruptedException {
        log.info("{} start", taskName);
        long sleep = ThreadLocalRandom.current().nextLong(1, 10);
        log.info("{} need {} to finish",taskName, sleep * 100);
        long breakStep = ThreadLocalRandom.current().nextLong(1, 100);
        for (int i = 0; i < 100; i++) {
            Thread.sleep(sleep);
            if (ex != null && i == breakStep) {
                log.info("{} throw exception", taskName);
                throw ex;
            }
        }
        log.info("{} was done after {} ms",taskName, sleep * 100);
        return taskName;
    }

}
