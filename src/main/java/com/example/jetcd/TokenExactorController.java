package com.example.jetcd;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class TokenExactorController {

    @GetMapping("check_token")
    public String checkToken(@RequestParam(required = false) String input) {
        try {
            TokenExactor tokenExactor = new DefaultTokenExactor();
            String token = tokenExactor.exact(input);
            log.info("token length: {}", token.length());
            return "token is: " + token;
        } catch (Exception ex) {
            log.error("ERROR: " , ex);
        }
        return "ERROR";
    }

}
