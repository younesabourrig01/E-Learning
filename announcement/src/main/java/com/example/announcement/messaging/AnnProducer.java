package com.example.announcement.messaging;

import com.example.announcement.config.RabbitMQConfig;
import com.example.announcement.dto.AnnResponseDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AnnProducer {

    private final RabbitTemplate rabbitTemplate;

    public AnnProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendAnnouncementCreated(AnnResponseDTO announcement) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                "announcement.created",
                announcement
        );
    }

    public void sendAnnouncementDeleted(Long announcementId) {
        Map<String, Object> payload = Map.of(
                "event", "ANNOUNCEMENT_DELETED",
                "id", announcementId
        );
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                "announcement.deleted",
                payload
        );
    }
}
