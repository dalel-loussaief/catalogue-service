
package com.example.tpspringmono.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public TopicExchange exchange1() {
        return new TopicExchange("EX1", true, false);
    }

    @Bean
    public Queue queue1() {
        return new Queue("QU1", true);
    }

    @Bean
    public Binding binding(TopicExchange exchange1, Queue queue1) {
        return BindingBuilder
                .bind(queue1)
                .to(exchange1)
                .with("produuit.delete");
    }

    @Bean
    public MessageConverter messageConvert() {
        return new Jackson2JsonMessageConverter();
    }
}
