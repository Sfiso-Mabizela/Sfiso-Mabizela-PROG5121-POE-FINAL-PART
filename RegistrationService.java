/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationservice;

/**
 *
 * @author Sfiso
 */
 import java.util.Scanner;
 public class RegistrationService { 
     
     static String[] sentMessages = new String[100];
               static String[] disregarededMessages = new String[100];
                       static String[] storedMessages = new String[100];
                               static String[] messageHashes = new String[100];
                                       static String[] messageIDs = new String[100];
                  static int storedCount = 0;
                      
        public static void main(String[] args) {
 
  Scanner input = new Scanner(System.in);

 String user;
String pass;
String cell;                

 String firstName;
 String lastName;
 String loginUser;
 String loginPass;




              System.out.println("\n==== Welcome to NewGenCom ====\n");

    System.out.print("Enter User: ");
    user = input.nextLine();

    System.out.print("Enter Password: ");
    pass = input.nextLine();

    System.out.print("Enter [SA] Cell Number: ");
    cell = input.nextLine();

    // UserName conditions
    if(!(user.contains("_") && user.length() <=5)){
        System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
    }else {
        System.out.println("User name successfully captured");
    }

    // Password conditions
    boolean hasCap = !
            pass.equals(pass.toLowerCase());
    boolean hasNum = pass.matches(".*\\d.*");
    boolean hasSpecial = pass.matches(".*[!@#$%^&*()].*");
    if(pass.length() >= 8 && hasCap && hasNum && hasSpecial){
        System.out.println("Password successfully captured");
    }else{
        System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        return;
    }



    // Cell Number conditions

      //--- REFERENCE FOR TASK 1 (b) ---
      //This regular expression was researched to validate
      //SA international phone format (+27)
      //Source: Oracle Java Documentation - Pattern Class
      //Link: https://docs.oracle.com/javase/8/docs/api/java/util/regex/pattern.html
      String cellRegex = "^\\+27\\d{9}$";

    if(cell.matches(cellRegex)){
        System.out.println("Cell phone number successfully added");
    }else {
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
    }

System.out.println("\n====LOGIN====\n");
    System.out.print("Enter First Name: ");
    firstName = input.nextLine();


    System.out.print("Enter Last Name: ");
    lastName = input.nextLine();


    System.out.print("Enter Username: ");
    loginUser = input.nextLine();

    System.out.print("Enter Password: ");
    loginPass = input.nextLine();

if(loginUser.equals(user) && loginPass.equals(pass)){
    System.out.print("\nWelcome " + firstName + ", " + lastName + " it is great to see you again.\n");
}else{
    System.out.print("Username or password incorrect, please try again.");

}
  
//We start by checking if the user succesfully logged in 
    Login loginObj = new Login();
   boolean loginSucceeded = loginObj.loginUser(loginUser, user, loginPass, pass);
  
   if(loginSucceeded){
   System.out.println("\nWelcome to QuickChat\n");
   
 //this variable will remember the very last message you sent   
   String lastMessage = "No message sent yet.";
   
 
 //We ask the user how many messsages they want to handle in this session  
   System.out.println("How many messages do you wish to enter? ");
        int numMessage = input.nextInt();
                         input.nextLine();
        
             //counter keeps tracks of how many messages we've finished            
             int messageSent = 0;
   
   
  
   int choice = 0;
   
 //This loops keeps the menue running untill you choose quit or reach limit  
   while (choice != 3 && messageSent < numMessage){
       System.out.println("\n---Main Menu---");
       
       System.out.println("1] Send a Message");
       
       System.out.println("2] Show sent message");
       
       System.out.println("3] Quit");
       
       System.out.println("4] Stored Messages Menu");
       
       System.out.println("Select an option");
   
       
         choice = input.nextInt();
                   input.nextLine();
     if (choice == 1){
       //collecting message from the user
         System.out.println("Who are you sending to?");
            String recipient = input.nextLine();
   
      System.out.println("Enter your message");
      String msg = input.nextLine();
        //We create a new 'message' object to hold this specific data
       Messsage msgObj = new
              Messsage(recipient, msg);
   //Logic check: does the number start with +27 and is the message short enough?
      if(recipient.startsWith("+27") && recipient.length() <=13 && msg.length() <=250){ 
   
  
      
      System.out.println("\nMessage ID: " + msgObj.getMessageID());
          System.out.println("Message hash: " + msgObj.getMessageHash());
      System.out.println("Recipient :" + recipient);
       System.out.println("Message :" + msg);
     //Final action send, discard, or store
       System.out.println("\n1] Send Message\n2] Disregard\n3] Store\n"); 
      
      
      int finalAction = input.nextInt();
                         input.nextLine();
      if (finalAction == 1){
          System.out.println("Message successfully sent");
       // count this as a completed message 
          messageSent++;
          
          lastMessage = "Sent to: " + recipient + "\nMessages: " + msg;
            System.out.println(">>>>Message sent!<<<<");
              System.out.println("Message sent to " + recipient);
      
      
      }else if(finalAction == 2){
        System.out.println("Press 0 to delete the messege");
      
      
      }else if(finalAction == 3){
           System.out.println("Message succesfully stored");
            messageSent++;
      
      }else{  
     System.out.println("invalid menue option");
      }
      
      
      }else{
          // output of incorrect work
          System.out.println("Please enter a message of less than 250 characters.");
          System.out.println("Error: check recipient format (+27 and max 10 chars).");
      }
     
       addMessageToArray(msgObj.getMessageID(), msg, msgObj.getMessageHash());
    
     } else if(choice == 2){
        System.out.println("Feature coming soon!!......");
    }
           
    else if (choice == 4){
    boolean inSubMenu = true;
      System.out.println("\n---STORED MESSAGES");    
     System.out.println("a] Dispaly all the stored messages"); 
      System.out.println("b] Display the longest stored message"); 
      System.out.println("c] search for message by ID"); 
      System.out.println("d] search all messages for a specific recipient"); 
      System.out.println("e] Delete a message using Message Hash"); 
      System.out.println("f] Display Task Report (ALL Details)"); 
      System.out.println("g] Return to main menu"); 
       System.out.println("Select an option (a-g): "); 
    
    String subChoice = input.next().toLowerCase();
    input.nextLine();
    
    switch(subChoice){
        case "a":
            displaySendersAndRecipients(loginUser);
              break;
        case "b":
            displayLongestMessage();
              break;
        case "c":
            System.out.print("Enter Message ID to Search: ");
           String searchId = input.nextLine();
           searchById(searchId);
           break;
        case "d":
            System.out.print("Enter Recipient Cell Number or Keyword: ");
           String recipientNum = input.nextLine();
           searchByRecipientNum(recipientNum);
           break;
        case "e":
            System.out.print("Enter Message Hash to delete: ");
           String hashToDelete = input.nextLine();
           searchByHash(hashToDelete);
           break;
        case "f":
           displayFullReport();
           break;
        case "g":
            System.out.println("Returning to Main Menu");
            inSubMenu = false;
        default:
            System.out.println("Invalid choice. please select a valid letter option (a-g).");
    }
    }
     System.out.println("Total messages sent during session: " + messageSent);
   }
 
   //Gemini.(2026). AI Assistang conversation regarding Java parallel arrays and Junit automated testing.  
  //Avaliable at: https://gemini.google.com[Accessed 6 June 2026].  
   
   }
        }public static void addMessageToArray(String id, String content, String hash) {
        if (storedCount < 100) {
            messageIDs[storedCount] = id;
            storedMessages[storedCount] = content;
            messageHashes[storedCount] = hash;
            storedCount++;
        }
    
     } public static void displaySendersAndRecipients(String currentUsername) {
        System.out.println("\n--- STORED MESSAGES: SENDERS & RECIPIENTS ---");
        if (storedCount == 0) {
            System.out.println("No stored messages found.");
            return;
        }
        for (int i = 0; i < storedCount; i++) {
            System.out.println("[" + messageIDs[i] + "] Sender: " + currentUsername + " -> Content: " + storedMessages[i]); 
        }
    }
 
   // Option b: Find and display the longest stored message
    public static void displayLongestMessage() {
        System.out.println("\n--- LONGEST STORED MESSAGE ---");
        if (storedCount == 0) {
            System.out.println("No stored messages found.");
            return;
        }
        String longest = storedMessages[0];
        for (int i = 1; i < storedCount; i++) {
            if (storedMessages[i] != null && storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        System.out.println("Longest Message: \"" + longest + "\"");
        System.out.println("Length: " + longest.length() + " characters.");
    }

    // Option c: Search for message details using its unique ID
    public static void searchById(String searchId) {
        System.out.println("\n--- SEARCH BY ID: " + searchId + " ---");
        boolean found = false;
        for (int i = 0; i < storedCount; i++) {
            if (messageIDs[i] != null && messageIDs[i].equalsIgnoreCase(searchId)) {
                System.out.println("ID Found!");
                System.out.println("Message: " + storedMessages[i]);
                System.out.println("Hash: " + messageHashes[i]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Error: Message ID '" + searchId + "' not found.");
        }
    }

    // Option d: Search all messages for a specific recipient content
    public static void searchByRecipientNum(String recipientNum) {
        System.out.println("\n--- SEARCH BY RECIPIENT: " + recipientNum + " ---");
        boolean found = false;
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null && storedMessages[i].contains(recipientNum)) {
                System.out.println("[" + messageIDs[i] + "] -> " + storedMessages[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No messages found containing recipient data: " + recipientNum);
        }
    }

    // Option e: Delete a message using its unique Hash code
    public static void searchByHash(String hashToDelete) {
        System.out.println("\n--- DELETE BY HASH ---");
        boolean found = false;
        for (int i = 0; i < storedCount; i++) {
            if (messageHashes[i] != null && messageHashes[i].equals(hashToDelete)) {
                // Shifting elements to close the gap in parallel arrays
                for (int j = i; j < storedCount - 1; j++) {
                    storedMessages[j] = storedMessages[j + 1];
                    messageIDs[j] = messageIDs[j + 1];
                    messageHashes[j] = messageHashes[j + 1];
                }
                storedMessages[storedCount - 1] = null;
                messageIDs[storedCount - 1] = null;
                messageHashes[storedCount - 1] = null;
                
                storedCount--; 
                System.out.println("Message with Hash [" + hashToDelete + "] successfully deleted.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Error: Message Hash not found. No deletion occurred.");
        }
    }

    // Option f: Display Full Task Report
    public static void displayFullReport() {
        System.out.println("\n=======================================================");
        System.out.println("                STORED MESSAGES REPORT                 ");
        System.out.println("=======================================================");
        if (storedCount == 0) {
            System.out.println("               No messages inside storage.             ");
        } else {
            for (int i = 0; i < storedCount; i++) {
                System.out.println("ID: " + messageIDs[i]);
                System.out.println("Content: " + storedMessages[i]);
                System.out.println("Hash Code: " + messageHashes[i]);
                System.out.println("-------------------------------------------------------");
            }
        }
        System.out.println("Total Stored Entries: " + storedCount);
        System.out.println("=======================================================");
    }  
     
     
}
   
   
   
  //GeeksforGeeks. 2024. Scanner Class in Java. Available at:
  //https://www.geeksforgeeks.org/scanner-class-in-java/ 
 //[Accessed 17 May 2026] 
   
  
 //Oracle. 2024. Java Platform, Standard Edition 17 Development Kit (JDK 17) Documentation. Available at: 
//https://docs.oracle.com/en/java/javase/17/
//[Accessed 19 May 2026]
   
   
 
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
