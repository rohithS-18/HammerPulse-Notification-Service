package com.hammerpulse.notification.kafka.service;

import com.hammerpulse.notification.kafka.dto.EventEnvelope;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Component
public class EventPublisher {
    private final Sinks.Many<EventEnvelope> sink =
            Sinks.many().multicast().onBackpressureBuffer();

    public void publish(EventEnvelope event) {
        sink.tryEmitNext(event);
    }

    public Flux<EventEnvelope> flux() {
        return sink.asFlux();
    }
}
