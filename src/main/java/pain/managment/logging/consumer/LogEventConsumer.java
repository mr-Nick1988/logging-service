package pain.managment.logging.consumer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import pain.managment.logging.dto.LogEventDTO;
import pain.managment.logging.service.LoggingService;

@Slf4j
@Component
@RequiredArgsConstructor
public class LogEventConsumer {

    private final LoggingService loggingService;

    @KafkaListener(
            topics = "${kafka.topic.logging-events:logging-events}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeLogEvent(
            @Payload LogEventDTO logEvent,
            @Header (KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header (KafkaHeaders.OFFSET) long offset,
            Acknowledgment acknowledgment
            ){
        try{
            log.debug("Received log event from partition {} offset {}: {}",
                    partition, offset, logEvent.getMethodName());
            loggingService.processLogEvent(logEvent);
            acknowledgment.acknowledge();
            log.trace("Successfully processed log event: {}", logEvent.getMethodName());
        }catch (Exception e){
            log.error("Error processing log event: {}", logEvent, e);
            //!acknowledge - to retry
        }
    }


}
