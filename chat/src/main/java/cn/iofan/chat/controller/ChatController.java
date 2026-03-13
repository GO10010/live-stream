package cn.iofan.chat.controller;

import cn.iofan.chat.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import javax.servlet.http.HttpSession;

@Controller
public class ChatController {

    @GetMapping("/chat/{topicName}")
    public String toChatPage(@PathVariable String topicName, HttpSession session, Model model) {
        model.addAttribute("topicName", topicName);
        String loginUserNickname = session.getAttribute("loginUserNickname").toString();
        model.addAttribute("username", loginUserNickname);
        return "chat";
    }

    @MessageMapping("/chat.sendMessage/{topicName}") //socket请求地址
    @SendTo("/topic/public/{topicName}") //@SendTo注解表示当服务器有消息需要推送的时候，会对订阅了@SendTo中路径的浏览器发送消息。
    public ChatMessage sendMessage(@RequestBody ChatMessage chatMessage) {
        return chatMessage;
    }

    @MessageMapping("/chat.addUser/{topicName}") //socket请求地址
    @SendTo("/topic/public/{topicName}") //@SendTo注解表示当服务器有消息需要推送的时候，会对订阅了@SendTo中路径的浏览器发送消息。
    public ChatMessage addUser(@RequestBody ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
        return chatMessage;
    }
}
