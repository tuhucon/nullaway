package com.example.jetcd;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.protobuf.ProtobufHttpMessageConverter;

@Configuration
@Slf4j
public class BeanConfiguration {

    @Bean
    ProtobufHttpMessageConverter protobufHttpMessageConverter() {
        return new ProtobufHttpMessageConverter();
    }

    @Bean
    String getServiceName(EtcdProperties properties) {
        log.info("{}", properties);
        return "TestService";
    }


//    @Bean
//    Client getClient(EtcdProperties properties) throws ExecutionException, InterruptedException {
//        log.info("{}", properties);
//
//        String nodeId = UUID.randomUUID().toString();
//        log.info("node {} starting...", nodeId);
//
//        Client client = Client.builder()
//                .endpoints(properties.getEndpoints())
//                .build();
//        Election election = client.getElectionClient();
//        Lease lease = client.getLeaseClient();
//        Watch watch = client.getWatchClient();
//
//        //Election Leader
//        long leaseId = lease.grant(10L).get().getID();
//        var campaign = election.campaign(ByteSequence.from(properties.getElectionName(), StandardCharsets.UTF_8),
//                leaseId,
//                ByteSequence.from(nodeId, StandardCharsets.UTF_8));
//        var leader = campaign.get();
//        log.info("leader: {}", leader);
//        log.info("node {} become leader...", nodeId);
//
//        //Keep Alive
//        lease.keepAlive(leaseId, new StreamObserver<LeaseKeepAliveResponse>() {
//            @Override
//            public void onNext(LeaseKeepAliveResponse leaseKeepAliveResponse) {
//                log.info("{}", leaseKeepAliveResponse);
//            }
//
//            @Override
//            public void onError(Throwable throwable) {
//                log.error("error", throwable);
//            }
//
//            @Override
//            public void onCompleted() {
//
//            }
//        });
//
//        return client;
//    }
}
