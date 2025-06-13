/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart3;
import com.mycompany.poepart3.Message;
import com.mycompany.poepart3.MessageManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author RC_Student_lab
 */
public class MessageManagerTest {
    
 private MessageManager manager;
    private Message msg1, msg2, msg4, msg5;

    @BeforeEach
    public void setup() {
        manager = new MessageManager();
        msg1 = new Message("+27834557896", "Developer", "Did you get the cake?", "Sent");
        msg2 = new Message("+27838884567", "Developer", "Where are you? You are late! I have asked you to be on time.", "Stored");
        msg4 = new Message("0838884567", "Developer", "It is dinner time!", "Sent");
        msg5 = new Message("+27838884567", "Developer", "Ok, I am leaving without you.", "Stored");

        manager.addMessage(msg1);
        manager.addMessage(msg2);
        manager.addMessage(msg4);
        manager.addMessage(msg5);
    }

    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {
        assertEquals(2, manager.sentMessages.size());
        assertEquals("Did you get the cake?", manager.sentMessages.get(0).getMessage());
        assertEquals("It is dinner time!", manager.sentMessages.get(1).getMessage());
    }

    @Test
    public void testLongestSentMessage() {
        Message longest = manager.getLongestSentMessage();
        assertEquals("Did you get the cake?", longest.getMessage());
    }

    @Test
    public void testSearchByMessageId() {
        String idToSearch = msg4.getId();
        Message found = manager.searchById(idToSearch);
        assertNotNull(found);
        assertEquals("It is dinner time!", found.getMessage());
    }

    @Test
    public void testSearchByRecipient() {
        List<Message> messages = manager.searchByRecipient("+27838884567");
        assertEquals(2, messages.size());
        assertEquals("Where are you? You are late! I have asked you to be on time.", messages.get(0).getMessage());
        assertEquals("Ok, I am leaving without you.", messages.get(1).getMessage());
    }

    @Test
    public void testDeleteMessageByHash() {
        int hashToDelete = msg2.getHash();
        boolean result = manager.deleteByHash(hashToDelete);
        assertFalse(result); // msg2 is stored, not sent
    }

    @Test
    public void testDisplayReport() {
        manager.displaySentMessagesReport();
        assertEquals(2, manager.sentMessages.size());
    }
}


    

