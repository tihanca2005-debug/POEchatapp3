/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchattapp;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Student
 */
class Message {
    
    //Private variables
    private String messageID;
    private String messageHash;
    private String messageRecipient;
    private String message;
    
    //List to store sent messages
    private static ArrayList<Message>sentMessages = new ArrayList<>();
    
    //Set recipient number 
    public void setRecipient(String messageRecipient){
        this.messageRecipient = messageRecipient;
    }
   //Set message and limit to 250 characters 
    public void setMessage(String message){
        if(message.length()>250){
         this.message = message.substring(0, 250);
        }else {
            this.message = message;
        }
        
    }
    //Get message ID
    public String getMessageID(){
        return messageID;
    }
    public void setMessageID(String messageID){
      this.messageID = messageID;  
        
    }
    //Get message hash
    public String getMessageHash(){
        return messageHash;
    }
    public void setMessageHash(){
        this.messageHash = messageHash;
    }
    
    //Get recipient
    public String getRecipient(){
        return messageRecipient;
    }
    public void setRecipient(){
        this.messageRecipient = messageRecipient;
    }
 
    
    //Get message text
    public String getMessage(){
        return message;
    }
    //Generate 10 digit random ID using a loop
    public void generateMessageID(){
      Random rand = new Random();  
      String id ="";  
      for(int i= 0; i < 10; i++){
        int digit = rand.nextInt(10);
        id = id + digit;
    }  
     this.messageID = id;   
    }
    //Check if ID is 10 digits
    public boolean checkMessageID(){
        return messageID!= null && messageID.length()==10;
    }
    //Check if recipient starts with +27 and is 12 characters
    public String checkRecipientCell(){
        if(messageRecipient!= null && messageRecipient.startsWith("+27")&&messageRecipient.length()==12){
            return "Cellphone number successfully captured";
        }else{
            return "Cellphone number incorrectly formatted";
        }
    }
    //Create hash using substring and loop counter
    public void createHash(int messageNo){
     if(message==null || message.isEmpty())return;   
        
     String first2 = messageID.substring(0, 2);
     String[] words = message.trim().split("");
     String firstWord = words[0].toUpperCase();
     String lastWord = words[words.length - 1 ].toUpperCase();
       
     //Build hash format: 38:0:HITONIGHT
     this.messageHash = first2 + ":" +messageNo + ":" + firstWord+ lastWord;
    }
    //Return message status based on user choice
    public String sentMessage(int choice){
     if(choice==1)return "Message successfully sent";
     if(choice==2)return"Message disregarded";  
     if(choice==3)return"Message stored to send later";  
       return "Invalid choice"; 
    }
   //Save message to JSON file 
    public void storeMessage(){
        try {
            FileWriter writer = new FileWriter("messagea.json",true);
            String json = "{\"id\":\""+messageID+"\",\"hash\":\""+messageHash+
                    "\",\"recipient\":\""+messageRecipient+"\",\"message\":\""+message+"\"}";
           writer.write(json);
            writer.close();
        }catch(IOException e){
            System.out.println("Error saving message");
        }
    }
    //Add message to sent list
    public void addSentMessage(Message msg){
        sentMessages.add(msg);
    }
    //Print all sent messages
    public void printMessages(){
        if(sentMessages.isEmpty()){
            System.out.println("No mesages sent yet.");
            return;
        }
        for (Message m : sentMessages){
            System.out.println("ID :" + m.messageID+"| To;"+m.messageRecipient+" |Msg:"+m.message);
        }
    }
    //Return total number of sent messages
    public int returnTotalMessages(){
        return sentMessages.size();
    }
    
}


