/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchattapp;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class QuickChattApp {

    public static void main(String[] args) {
        //Create an object for the Scanner class   
      Scanner input=new Scanner(System.in);  
        
     //Create login object to allow input validation
      Login login = new Login();
      
      //Create new message object
      Message message = new Message();
      
   //Declare variables     
   String name,surname,username,password,cellphoneNumber;     
        
   //Ask user to input their details     
  System.out.print("Enter your name : ");
   name = input.nextLine();
   
  System.out.print("Enter your surname : ");      
   surname = input.nextLine();
   
  System.out.print("Enter your username : ");
   username = input.nextLine();
   
   //Validate
   if(login.checkuserName(username)){
       System.out.println("Username successfully captured.");
   }else{
       System.out.println("Username not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
   }
   
  System.out.print("Enter your password : ");
   password = input.nextLine();
   
   //Validate
   if(login.checkPasswordComplexity(password)){
       System.out.println("Password successfully captured.");
   }else{
       System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
   }
   
  System.out.print("Enter your cellphone number : ");
   cellphoneNumber = input.nextLine();
        
   //Validate
   
     if(login.checkCellphoneNumber(cellphoneNumber)){
       System.out.println("Cell phone number successfully added.");
     }else{
       System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
     } 
     
     //Display the registration status
     System.out.println(login.registerUser(name, surname, username, password, cellphoneNumber));

    //Declare temporary variables to allow user to login
    String loginUsername, loginPassword;
    
    System.out.println("***********LOGIN***********");
    
    System.out.println("Please enter your login username : ");
    loginUsername = input.nextLine();
    
    System.out.println("Please enter your login password : ");
    loginPassword = input.nextLine();
    
    //Check login and show welcome message
    String loginStatus =login.returnLoginStatus(name, surname, username, password, loginUsername, loginPassword);
    
        System.out.println(loginStatus);
    
    //If login was successful, go to menu
    if(loginStatus.contains("Welcome")){
        runQuickChatMenu(input);
    }else{
        System.out.println("Exiting program");
    }
    
}

//Method to run the messaging menu
 public static void runQuickChatMenu(Scanner input){
     Message messageHandler = new Message();
     int messageCount=0;
     
     Task task = new Task();
        boolean running = true;
       
        while (running){
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.print("");
            
     System.out.println("How many messages do you want to send? ");
     int messagesToSend = input.nextInt();
     input.nextLine();
     
     
     //Loop for each message
     for(int i= 0 ; i < messagesToSend ; i++){
     System.out.println("Message"+ (messageCount+ 1 )+"---");
     
     System.out.println("Enter recipient number(start with +27 or 0):");
     String messageRecipient = input.nextLine();
     
     System.out.println("Enter message(maximum of 250 words): ");
     String text = input.nextLine();
     
     //message object
     Message newMessage = new Message();
     newMessage.setRecipient(messageRecipient);
     newMessage.setMessage(text);
     newMessage.generateMessageID();
     newMessage.createHash(messageCount);
     
     //Display message details
     System.out.println("Message ID : "+newMessage.getMessageID());
     System.out.println("Message Hash : "+newMessage.getMessageHash());
     System.out.println("Recipient : "+newMessage.getRecipient());
     System.out.println("Message : "+newMessage.getMessage());
     System.out.println("Recipient check : "+newMessage.checkRecipientCell());
     
     //Menu options
     System.out.println("1.Send Message");
     System.out.println("2.Disregard Message");
     System.out.println("3.Store Message to send later");
     System.out.println("Choose option: ");
     int choice = input.nextInt();
     input.nextLine();
     
     //Process choice
     String result = newMessage.sentMessage(choice);
     System.out.println(result);
     
    if(choice==1){ 
     messageHandler.addSentMessage(newMessage);
     newMessage.storeMessage();
     messageCount++;
 }else if (choice==2){
        System.out.println("Message deleted");
 }else if(choice==3){
     newMessage.storeMessage();
        System.out.println("Message stored");
 }
 } 
     //Show all sent messages at the end
     System.out.println("\n---Sent Messages ---");
     messageHandler.printMessages();
     System.out.println("Total messages sent:"+messageHandler.returnTotalMessages());
    }
}
 