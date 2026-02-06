package com.hammerpulse.notification.kafka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventEnvelope<T> {
    public String eventId;
    public String eventType;
    public Instant occurredAt;
    public int version;
    public String producer;
    public T data;
}
