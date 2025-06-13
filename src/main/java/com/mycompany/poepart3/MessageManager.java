/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart3;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MessageManager {
    public List<Message> sentMessages = new ArrayList<>();
    public List<Message> disregardedMessages = new ArrayList<>();
    public List<Message> storedMessages = new ArrayList<>();
    public List<Integer> messageHashes = new ArrayList<>();
    public List<String> messageIds = new ArrayList<>();

    public void addMessage(Message message) {
        switch (message.getFlag()) {
            case "Sent" -> sentMessages.add(message);
            case "Stored" -> storedMessages.add(message);
            default -> disregardedMessages.add(message);
        }
        messageHashes.add(message.getHash());
        messageIds.add(message.getId());
    }

    public void displaySendersAndRecipients() {
        for (Message m : sentMessages) {
            System.out.println("Sender: " + m.getSender() + " | Recipient: " + m.getRecipient());
        }
    }

    public Message getLongestSentMessage() {
        return sentMessages.stream()
                .max(Comparator.comparingInt(m -> m.getMessage().length()))
                .orElse(null);
    }

    public Message searchById(String id) {
        return sentMessages.stream().filter(m -> m.getId().equals(id)).findFirst()
                .orElse(null);
    }

    public List<Message> searchByRecipient(String recipient) {
        return Stream.concat(sentMessages.stream(), storedMessages.stream())
                .filter(m -> m.getRecipient().equals(recipient))
                .collect(Collectors.toList());
    }

    public boolean deleteByHash(int hash) {
        Iterator<Message> iterator = sentMessages.iterator();
        while (iterator.hasNext()) {
            Message m = iterator.next();
            if (m.getHash() == hash) {
                iterator.remove();
                messageHashes.remove((Integer) hash);
                return true;
            }
        }
        return false;
    }

    public void displaySentMessagesReport() {
        for (Message m : sentMessages) {
            System.out.println("Message Hash: " + m.getHash());
            System.out.println("Recipient: " + m.getRecipient());
            System.out.println("Message: " + m.getMessage());
            System.out.println("--------------------------------");
        }
    }
}
