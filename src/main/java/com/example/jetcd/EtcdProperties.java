package com.example.jetcd;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.net.URI;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "etcd")
@Data
@Validated
@SuppressWarnings("NullAway.Init")
public class EtcdProperties {

    @NotEmpty
    private List<URI> endpoints;

    @NotEmpty
    private String electionName;

    @NotEmpty
    private String memberName;
}
