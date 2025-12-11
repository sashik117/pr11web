package org.example.chat.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatPageController {

    @GetMapping({"/", "/chat"})
    public String chatPage() {
        return "chat"; // chat.html має бути в resources/templates/
    }
}
