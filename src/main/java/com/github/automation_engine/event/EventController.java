package com.github.automation_engine.event;

import com.github.automation_engine.event.dto.CreateEventRequest;
import com.github.automation_engine.producer.KafkaEventProducer;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventController {
    private static final Logger logger = LoggerFactory.getLogger(EventController.class);
    private final KafkaEventProducer kafkaEventProducer;
    public EventController(KafkaEventProducer kafkaEventProducer) {
        this.kafkaEventProducer = kafkaEventProducer;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void publishEvent(@Valid @RequestBody CreateEventRequest request){
        Event event = new Event(request.getType(), request.getPayload());
        logger.info("Event received: {}" , event.getType());
        kafkaEventProducer.sendEvent(event);
    }
}
