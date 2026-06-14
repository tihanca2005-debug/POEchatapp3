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
        
        while (running) {
            System.out.println("\n1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            System.out.println("4. Stored Messages");
            System.out.print("Choose option: ");
            int mainChoice = input.nextInt();
            input.nextLine();
            
            switch (mainChoice) {
                case 1:
                    System.out.print("How many messages do you want to send? ");
                    int messagesToSend = input.nextInt();
                    input.nextLine();
                    
                    // Add Message Feature:  allows user to enter assigned number
                    for (int i = 0; i < messagesToSend; i++) {
                        Message newMessage = new Message();
                        System.out.println("Message " + (task.totalCount + 1) + " ---"); 
                        System.out.print("Enter recipient number (start with +27 or 0): ");
                        newMessage.setRecipient(input.nextLine());
                        System.out.print("Enter message (maximum of 250 words): ");
                        newMessage.setMessage(input.nextLine());
    
     
     //message object
     newMessage.generateMessageID();
     newMessage.createHash(task.totalCount);
     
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
     System.out.println(newMessage.sentMessage(choice));
                        
        // Populate arrays 
         task.messageID[task.totalCount] = newMessage.getMessageID();
         task.messageHash[task.totalCount] = newMessage.getMessageHash();
         task.messageRecipient[task.totalCount] = newMessage.getRecipient();
                        
            if (choice == 1) {
                task.sentMessages[task.sentCount] = newMessage.getMessage();
                task.sentCount++;
            } else if (choice == 2) {
                task.disregardedMessages[task.disregardCount] = newMessage.getMessage();
                task.disregardCount++;
            } else if (choice == 3) {
                task.storedMessages[task.storedCount] = newMessage.getMessage();
                task.storedCount++;
                newMessage.storeMessage();
               }
                        task.totalCount++;
                    }
                    break;
                case 2:
                    System.out.println("\n--- Sent Messages ---");
                    for (int i = 0; i < task.sentCount; i++) {
                        System.out.println(task.sentMessages[i]);
                    }
                    System.out.println("Total messages sent: " + task.sentCount);
                    break;
                case 3:
                    running = false;
                    break;
                case 4:
                    storedMessagesMenu(task, input);
                    break;
            }
        }
    }
    
    // Part 3: Stored Messages Menu – features a-f
    public static void storedMessagesMenu(Task task, Scanner input) {
        System.out.println("\n--- Stored Messages Menu ---");
        System.out.println("a) Display sender and recipient");
        System.out.println("b) Display longest message");
        System.out.println("c) Search Message ID");
        System.out.println("d) Search by recipient");
        System.out.println("e) Delete by hash");
        System.out.println("f) Display report");
        System.out.print("Choose option: ");
        String choice = input.nextLine();
        
        switch (choice) {
            case "a":
                for (int i = 0; i < task.storedCount; i++) {
                    System.out.println("Stored Message: " + task.storedMessages[i]);
                }
                break;
            case "b":
                System.out.println("Longest message: " + task.findLongestStoredMessage());
                break;
            case "c":
                System.out.print("Enter Message ID: ");
                System.out.println(task.searchMessageID(input.nextLine()));
                break;
            case "d":
                System.out.print("Enter recipient: ");
                System.out.println(task.searchByRecipient(input.nextLine()));
                break;
            case "e":
                System.out.print("Enter message hash: ");
                System.out.println(task.deleteByHash(input.nextLine()));
                break;
            case "f":
                task.displayReport();
                break;
        }
    }
}

