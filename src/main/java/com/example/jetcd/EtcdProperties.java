package com.example.jetcd;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "etcd")
@Data
public class EtcdProperties {

    private List<URI> endpoints;

    private String electionName;

    private String memberName;
}
