package cn.iofan.chat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker //注解表示开启使用STOMP协议来传输基于代理的消息，Broker就是代理的意思
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic", "/topic-data");//方法用来配置消息代理，由于我们是实现推送功能，这里的消息代理是/topic
        //registry.enableSimpleBroker("/topic","/user");//topic用来广播，user用来实现p2p
    }

    /**
     * 方法表示注册STOMP协议的节点，并指定映射的URL
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws").withSockJS(); //这一行代码用来注册STOMP协议节点，同时指定使用SockJS协议。
        registry.addEndpoint("/ds").withSockJS(); //这一行代码用来注册STOMP协议节点，同时指定使用SockJS协议。
        //registry.addEndpoint("/queueServer").withSockJS(); //注册两个STOMP的endpoint，分别用于广播和点对点
    }

}
