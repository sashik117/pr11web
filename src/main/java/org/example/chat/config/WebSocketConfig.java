package org.example.chat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Налаштовуємо брокер, який надсилатиме повідомлення клієнтам,
        // підписаним на /topic
        config.enableSimpleBroker("/topic");

        // Префікс для повідомлень, які клієнти надсилають на сервер
        // (наприклад, /app/chat.sendMessage)
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Реєструємо ендпоінт WebSocket (HTTP-шлях для підключення)
        registry.addEndpoint("/ws")
                // !!! КРИТИЧНЕ ОНОВЛЕННЯ ДЛЯ ХОСТИНГУ !!!
                // Дозволяємо підключення з будь-якого домену (*).
                // Це вирішує помилку 403 Forbidden, викликану CORS на Railway.
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}