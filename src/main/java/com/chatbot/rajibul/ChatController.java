package com.chatbot.rajibul;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class ChatController {
    @Autowired
    private ChatServices chatServices;

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);


    @PostMapping
    public String recieveMessage(@RequestBody ChatMessages request){



        logger.info("From: {}", request.getFrom());
        logger.info("Message: {}", request.getMessages());

        String reply = chatServices.getReply(request.getMessages());

        logger.info("Reply: {}", reply);
        return reply;
    }
}
