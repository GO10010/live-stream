package cn.iofan.white.controller;

import cn.iofan.white.model.WhiteMessage;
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
public class WhiteController {

    @GetMapping("/white/{topicName}")
    public String toChatPage(@PathVariable String topicName, HttpSession session, Model model) {
        model.addAttribute("topicName", topicName);
        return "white";
    }

    @MessageMapping("/white.sendMessage/{topicName}") //socket请求地址
    @SendTo("/topic-data/public/{topicName}") //@SendTo注解表示当服务器有消息需要推送的时候，会对订阅了@SendTo中路径的浏览器发送消息。
    public WhiteMessage sendMessage(@RequestBody WhiteMessage whiteMessage) {
        return whiteMessage;
    }

    /**
     * 学生端页面
     * @param topicName
     * @param session
     * @param model
     * @return
     */
    @GetMapping("/white2/{topicName}")
    public String toChatPage2(@PathVariable String topicName, HttpSession session, Model model) {
        model.addAttribute("topicName", topicName);
        return "white2";
    }
}
