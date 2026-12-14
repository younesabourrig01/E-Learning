package com.example.announcement.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "announcement.exchange";
    public static final String QUEUE_NAME = "announcement.queue";
    public static final String ROUTING_KEY_PATTERN = "announcement.*";

    @Bean
    public TopicExchange announcementExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue announcementQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public Binding announcementBinding(Queue announcementQueue, TopicExchange announcementExchange) {
        return BindingBuilder
                .bind(announcementQueue)
                .to(announcementExchange)
                .with(ROUTING_KEY_PATTERN);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter);
        return template;
    }
}

