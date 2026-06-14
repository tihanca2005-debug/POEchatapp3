/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchattapp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author Student
 */
class Task {
        // Arrays for sent, disregarded, stored messages 
    String[] sentMessages = new String[100];
    String[] disregardedMessages = new String[100]; 
    String[] storedMessages = new String[100];
    String[] messageHash = new String[100];
    String[] messageID = new String[100];
    String[] messageRecipient = new String[100];
    int sentCount = 0, disregardCount = 0, storedCount = 0, totalCount = 0;

    // Read JSON file into array 
    public Task() {
        try (BufferedReader br = new BufferedReader(new FileReader("messages.json"))) {
            String line;
            while ((line = br.readLine())!= null && storedCount < 100) {
                if (line.contains("\"message\":\"")) {
                    int start = line.indexOf("\"message\":\"") + 11;
                    int end = line.lastIndexOf("\"}");
                    storedMessages[storedCount] = line.substring(start, end);
                    storedCount++;
                }
            }
        } catch (IOException e) {
          
        }
    }

    // Feature b: Display longest message
    public String findLongestStoredMessage() {
        String longest = "";
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i]!= null && storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        return longest;
    }

    // Feature c: Search Message ID
    public String searchMessageID(String id) {
        for (int i = 0; i < totalCount; i++) {
            if (messageID[i]!= null && messageID[i].equals(id)) {
                return "Recipient: " + messageRecipient[i] + ", Message: " + getMessageByIndex(i);
            }
        }
        return "Message ID not found";
    }

    // Feature d: Search Array for recipient 
    public String searchByRecipient(String recipient) {
        String result = "";
        for (int i = 0; i < totalCount; i++) {
            if (messageRecipient[i]!= null && messageRecipient[i].equals(recipient)) {
                result += getMessageByIndex(i) + "\n";
            }
        }
        return result.isEmpty()? "No messages found" : result.trim();
    }

    // Delete Message using message Hash – 8-10 marks
    public String deleteByHash(String hash) {
        for (int i = 0; i < totalCount; i++) {
            if (messageHash[i]!= null && messageHash[i].equals(hash)) {
                String deletedMsg = getMessageByIndex(i);
                // Shift arrays left to remove
                for (int j = i; j < totalCount -  1; j++) {
                    messageID[j] = messageID[j + 1];
                    messageHash[j] = messageHash[j + 1];
                    messageRecipient[j] = messageRecipient[j + 1];
                }
                totalCount--;
                return "Message \"" + deletedMsg + "\" successfully deleted.";
            }
        }
        return "Message hash not found";
    }

    private String getMessageByIndex(int index) {
        for (int i = 0; i < sentCount; i++) {
            if (messageID[index]!= null && messageID[index].equals(messageID[i])) return sentMessages[i];
        }
        for (int i = 0; i < storedCount; i++) {
            if (messageID[index]!= null && messageID[index].equals(messageID[i])) return storedMessages[i];
        }
        return "";
    }

    // Display Message Report – 8-10 marks
    public void displayReport() {
        System.out.println("--- Message Report ---");
        for (int i = 0; i < totalCount; i++) {
            if (messageHash[i]!= null) {
                System.out.println("Hash: " + messageHash[i] +
                        " | Recipient: " + messageRecipient[i] + " | Message: " + getMessageByIndex(i));
            }
        }
    }
}



