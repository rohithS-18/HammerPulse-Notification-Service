package com.hammerpulse.notification.kafka.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.hammerpulse.notification.kafka.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ConsumeAuctionBidData {
    @Autowired
    private EventPublisher eventPublisher;

    @KafkaListener(topics="auction-events", groupId = "auction-service")
    public void consumeAuctionEvents(EventEnvelope<?> event, Acknowledgment ack){
        log.info("recieved auction event "+event.getEventType()+" "+event.getEventType().equals("AUCTION_STARTED"));
        try{
            if(event.getEventType().equals("TEST_STARTED")) {
                ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
                AuctionStartedEvent auctionStartedEvent = objectMapper.convertValue(event.getData(), AuctionStartedEvent.class);
                System.out.println("Auction id " + auctionStartedEvent.getAuctionId());
            }
            else if(event.getEventType().equals("TEST-ENDED")){
                ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
                AuctionEndedEvent auctionEndedEvent = objectMapper.convertValue(event.getData(), AuctionEndedEvent.class);
                System.out.println("Auction id " + auctionEndedEvent.getAuctionId());
            }
            else if(event.getEventType().equals("TEST-Cancelled")){
                ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
                AuctionCancelledEvent auctionCancelledEvent = objectMapper.convertValue(event.getData(), AuctionCancelledEvent.class);
                System.out.println("Auction id " + auctionCancelledEvent.getAuctionId());
            }
            eventPublisher.publish(event);
        }catch(Exception e){
            log.error("Error while consuming auction ",e);
        }
    }

    @KafkaListener(topics="bid-events", groupId = "bid-service")
    public void consumeBidEvents(EventEnvelope<?> event, Acknowledgment ack){
        log.info("recieved bid event "+event.getEventType());
        try{
            if(event.getEventType().equals("BID_CREATED")) {
                ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
                BidCreatedEvent bidCreatedEvent = objectMapper.convertValue(event.getData(), BidCreatedEvent.class);
                System.out.println("bid id " + bidCreatedEvent.getAuctionId());
            }
            eventPublisher.publish(event);
        }catch(Exception e){
            log.error("Error while consuming auction ",e);
        }
    }
}
