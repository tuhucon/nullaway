package com.example.jetcd;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserProtoBufController {

    @GetMapping(path = "/user", produces = "application/x-protobuf")
    public ResponseEntity<byte[]> getUser() {
        // Create a dummy user object
        UserProto.User user = UserProto.User.newBuilder()
                .setId(1)
                .setName("John Doe")
                .setEmail("john.doe@example.com")
                .build();

        // Serialize to Protobuf bytes and send the response
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "application/x-protobuf")
                .body(user.toByteArray());
    }

    @GetMapping(path = "/userjson")
    public UserProto.User getUserJson() {
        return UserProto.User.newBuilder()
                .setId(2)
                .setName("chich choe")
                .setEmail("chichchoe@gmail.com")
                .build();
    }
}
