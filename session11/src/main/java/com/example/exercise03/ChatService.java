package com.example.exercise03;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ChatService {
    private final List<Message> messages = new ArrayList<>();

    public void sendMessage(String sender, String content) {
        messages.add(new Message(sender, content));
    }

    public List<Message> getHistory() {
        return messages;
    }

    public List<Message> filterBySender(String sender) {
        return messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .toList();
    }

    public List<Message> filterByDate(LocalDate targetDate) {
        return messages.stream()
                .filter(m -> m.getTimestamp().toLocalDate().equals(targetDate))
                .toList();
    }
}
