package com.chatbot.rajibul;

import org.springframework.stereotype.Service;

@Service
public class ChatServices {
    public String getReply(String messages){
        messages = messages.toLowerCase();

        if (messages.contains("hi")){
            return "Hello";
        }
        else if (messages.contains("bye")) {
            return "Goodbye";
        }
        else if (messages.contains("thank")){
            return "You're welcome!";
        }
        return "Sorry, I didn’t understand that.";
    }
}
