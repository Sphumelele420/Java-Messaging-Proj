/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart3;

import java.util.UUID;

public class Message {
    private String recipient;
    private String sender;
    private String message;
    private String flag; // Sent, Stored, Disregarded
    private String id;
    private int hash;

    public Message(String recipient, String sender, String message, String flag) {
        this.recipient = recipient;
        this.sender = sender;
        this.message = message;
        this.flag = flag;
        this.id = UUID.randomUUID().toString();
        this.hash = message.hashCode();
    }

    // Getters
    public String getRecipient() { return recipient; }
    public String getSender() { return sender; }
    public String getMessage() { return message; }
    public String getFlag() { return flag; }
    public String getId() { return id; }
    public int getHash() { return hash; }

    // New method: returns info or options related to sent messages
   public String sentMessagesOption() {
    return "What would you like to do with the message?\n" +
           "1. Send Message\n" +
           "2. Disregard\n" +
           "3. Store Message";
}

    // New method: placeholder logic to "store" the message
    public void storeMessage() {
        // This is a placeholder
        // Real logic should add the message to some storage (list, file, etc.)
        System.out.println("Storing message: \"" + message + "\" for recipient: " + recipient);
    }

    // New method: nicely formats the message details
    public String printMessages() {
        return "ID: " + id + "\nSender: " + sender + "\nRecipient: " + recipient +
               "\nFlag: " + flag + "\nMessage: " + message;
    }
    
}
