package com.example.jetcd;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
public class TokenExactorController {

    private final EtcdProperties etcdProperties;

    @GetMapping("check_token")
    public String checkToken(@RequestParam(required = false) String input) {
        TokenExactor tokenExactor = new DefaultTokenExactor();
        String token = tokenExactor.exact(input);
        if (token != null) {
            log.info("token length: {}", token.length());
        }
        log.info("etcd property name length: {}", etcdProperties.getElectionName().length());
        return "token is: " + token;
    }

}
