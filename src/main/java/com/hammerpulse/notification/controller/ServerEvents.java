package com.hammerpulse.notification.controller;

import com.hammerpulse.notification.kafka.service.EventPublisher;
import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;


@RestController
@RequestMapping("/server-events")
public class ServerEvents {
    @Autowired
    private EventPublisher eventPublisher;

    @GetMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<?>> getEvents() throws IOException {
        AtomicInteger counter=new AtomicInteger(1);
        return eventPublisher.flux()
                .map(event ->
                            ServerSentEvent.builder()
                                    .id(String.valueOf(counter.getAndIncrement()))
                                    .event(event.getEventType())
                                    .data(event.getData())
                                    .build()
                        );
    }
}
