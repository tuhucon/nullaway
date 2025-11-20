package com.example.jetcd;

import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "etcd")
@Data
public class EtcdProperties {

    private @Nullable List<URI> endpoints;

    private @Nullable String electionName;

    private @Nullable String memberName;
}
