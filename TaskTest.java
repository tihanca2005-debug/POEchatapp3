/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchattapp;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class TaskTest {
    
    public TaskTest() {
    }
    
   

    /**
     * Test of findLongestStoredMessage method, of class Task.
     */
    @Test
    public void testFindLongestStoredMessage() {
        System.out.println("findLongestStoredMessage");
        Task instance = new Task();
        String expResult = "";
        String result = instance.findLongestStoredMessage();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of searchMessageID method, of class Task.
     */
    @Test
    public void testSearchMessageID() {
        System.out.println("searchMessageID");
        String id = "0712345689";
        Task instance = new Task();
        String expResult = "Message ID not found";
        String result = instance.searchMessageID(id);
        assertEquals(expResult, result);
      
    }

    /**
     * Test of searchByRecipient method, of class Task.
     */
    @Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        String recipient = "0712345689";
        Task instance = new Task();
        String expResult = "No messages found";
        String result = instance.searchByRecipient(recipient);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of deleteByHash method, of class Task.
     */
    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        String hash = "15:30:WhereTime";
        Task instance = new Task();
        String expResult = "Message hash not found";
        String result = instance.deleteByHash(hash);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of displayReport method, of class Task.
     */
    @Test
    public void testDisplayReport() {
        System.out.println("displayReport");
        Task instance = new Task();
        instance.displayReport();
     
    }
    
}
