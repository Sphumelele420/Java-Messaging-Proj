/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart3;
import java.util.regex.*;
import javax.swing.*;
import java.util.ArrayList;

/**
 *
 * @author RC_Student_lab
 */
public class PoePart3 {
 private String username;
 private String password;
 private String cellPhoneNumber;
 private String firstName;
 private String lastName;

 
  public PoePart3(String username, String password, String cellPhoneNumber, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }
  
   // Method to check username format
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // Method to check password complexity
    public boolean checkPasswordComplexity() {
        String passwordPattern = "(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}";
        Pattern pattern = Pattern.compile(passwordPattern);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

    // Method to check cell phone number format
    public boolean checkCellPhoneNumber() {
        String phonePattern = "^\\+27\\d{9}$";  // South African phone number starts with +27 followed by 9 digits
        Pattern pattern = Pattern.compile(phonePattern);
        Matcher matcher = pattern.matcher(cellPhoneNumber);
        return matcher.matches();
    }

    // Method to register the user
    public String registerUser() {
        if (!checkUserName()) {
            return "Error: Username is not correctly formatted. Ensure your username contains an "
                    + "underscore and is no more than five characters.";
        }
        if (!checkPasswordComplexity()) {
            return "Error: Password is not correctly formatted. Ensure your password contains at least 8 characters,"
                    + " a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Error: Cell phone number is incorrectly formatted. Ensure it starts with +27 followed by 9 digits.";
        }
        return "Success: User successfully registered.";
    }

    // Method to check user login
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return enteredUsername.equals(this.username) && enteredPassword.equals(this.password);
    }

    // Method to return the login status message
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + " " + lastName + "! It is great to see you again.";
        } else {
            return "Error: Username or password incorrect. Please try again.";
        }
        
    }
  
    public static void main(String[] args) {
    // Output menu
        JOptionPane.showMessageDialog(null, 
            "***************************************\n" +
            "         Welcome to the Chat App      \n" +
            "***************************************", 
            "Chat App", JOptionPane.INFORMATION_MESSAGE);
        
        String username = "";
        String password = "";
        String cellPhoneNumber = "";
        String firstName = "";
        String lastName = "";

        // Create Account Section
        JOptionPane.showMessageDialog(null, "Create Your Account", "Account Creation", JOptionPane.INFORMATION_MESSAGE);

        // Method for username input validation
        while (true) {
            username = JOptionPane.showInputDialog("Enter your username (must contain _ and be ≤5 characters):");
            if (username == null) {
                JOptionPane.showMessageDialog(null, "Registration cancelled.");
                return; // Exit the registration process gracefully if user cancels
            }
            if (username.contains("_") && username.length() <= 5) {
                break; // Username is valid, exit the loop
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Invalid username format. Please ensure your username contains an underscore and is no more than"
                            + " five characters.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Method for password input validation
        while (true) {
            password = JOptionPane.showInputDialog("Enter your password (must have 8+ chars, capital, number, special char):");
            if (password == null) {
                JOptionPane.showMessageDialog(null, "Registration cancelled.");
                return; // Exit the registration process gracefully if user cancels
            }
            String passwordPattern = "(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}";
            Pattern pattern = Pattern.compile(passwordPattern);
            Matcher matcher = pattern.matcher(password);
            if (matcher.matches()) {
                break; // Password is valid, exit the loop
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Invalid password format. Please ensure the password contains at least 8 characters, "
                            + "a capital letter, a number, and a special character.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Method for cell phone number validation
        while (true) {
            cellPhoneNumber = JOptionPane.showInputDialog("Enter your South African cell phone number "
                    + "(starting with +27 followed by 9 digits):");
            if (cellPhoneNumber == null) {
                JOptionPane.showMessageDialog(null, "Registration cancelled.");
                return; // Exit the registration process gracefully if user cancels
            }
            String phonePattern = "^\\+27\\d{9}$"; // South African phone numbers
            Pattern pattern = Pattern.compile(phonePattern);
            Matcher matcher = pattern.matcher(cellPhoneNumber);
            if (matcher.matches()) {
                break; // Phone number is valid, exit the loop
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Invalid phone number format. Please ensure the phone number starts with +27 followed by 9 digits.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Ask for the user's first name and last name
        while (true) {
            firstName = JOptionPane.showInputDialog("Enter your first name:");
            if (firstName == null) {
                JOptionPane.showMessageDialog(null, "Registration cancelled.");
                return; // Exit the registration process gracefully if user cancels
            }
            if (!firstName.trim().isEmpty()) {
                break; // First name is valid, exit the loop
            } else {
                JOptionPane.showMessageDialog(null, "First name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        while (true) {
            lastName = JOptionPane.showInputDialog("Enter your last name:");
            if (lastName == null) {
                JOptionPane.showMessageDialog(null, "Registration cancelled.");
                return; // Exit the registration process gracefully if user cancels
            }
            if (!lastName.trim().isEmpty()) {
                break; // Last name is valid, exit the loop
            } else {
                JOptionPane.showMessageDialog(null, "Last name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Create a new user object with the input details
        PoePart3 user = new PoePart3(username, password, cellPhoneNumber, firstName, lastName);

        // Register the user and show the result
        String registrationMessage = user.registerUser();
        JOptionPane.showMessageDialog(null, registrationMessage, "Registration Status", 
            registrationMessage.startsWith("Success") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);

        // After registration and registration success message
if (registrationMessage.equals("Success: User successfully registered.")) {
    JOptionPane.showMessageDialog(null, "Now, please log in.", "Login", JOptionPane.INFORMATION_MESSAGE);

   boolean loggedIn = false;

while (!loggedIn) {
    String enteredUsername = JOptionPane.showInputDialog("Enter your username:");
    if (enteredUsername == null) {
        JOptionPane.showMessageDialog(null, "Login cancelled.");
        return; // Exit or break depending on your flow
    }

    String enteredPassword = JOptionPane.showInputDialog("Enter your password:");
    if (enteredPassword == null) {
        JOptionPane.showMessageDialog(null, "Login cancelled.");
        return;
    }

    String loginMsg = user.returnLoginStatus(enteredUsername, enteredPassword);
    JOptionPane.showMessageDialog(null, loginMsg, "Login Status",
        loginMsg.startsWith("Welcome") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);

    if (loginMsg.startsWith("Welcome")) {
        loggedIn = true; // Exit the login loop
    } else {
        continue; // Login failed, loop again
    }
}



   ArrayList<Message> sentMessages = new ArrayList<>();

        boolean running = true;
        while (running) {
            String menuChoice = JOptionPane.showInputDialog(
                "Please choose an option:\n" +
                "1. Send Messages\n" +
                "2. Show Recently Sent Messages\n" +
                "3. Quit"
            );

            if (menuChoice == null) {
                JOptionPane.showMessageDialog(null, "Menu cancelled. Returning to menu...");
                continue;
            }

            switch (menuChoice) {
                case "1":
                    int numMessages = 0;
                    try {
                        String input = JOptionPane.showInputDialog("How many messages would you like to send?");
                        if (input == null) break; // User cancelled
                        numMessages = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                        break;
                    }

                    for (int i = 0; i < numMessages; i++) {
                        String recipient = JOptionPane.showInputDialog("Enter recipient phone number (e.g. +27XXXXXXXXX):");
                        if (recipient == null) break;
                        String content = JOptionPane.showInputDialog("Enter your message:");
                        if (content == null) break;

                        String sender = username; // or however you track the current user
                        String flag = "Sent"; // if this is a sent message
                        Message message = new Message(recipient, sender, content, flag);
                        // Show options for what to do with the message
                        String optionsText = message.sentMessagesOption();
                        int choice = 0;
                        try {
                            String choiceInput = JOptionPane.showInputDialog(optionsText);
                            if (choiceInput == null) break;
                            choice = Integer.parseInt(choiceInput);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Invalid choice. Please enter 1, 2, or 3.");
                            continue;
                        }

                        switch (choice) {
                            case 1:
                                sentMessages.add(message);
                                JOptionPane.showMessageDialog(null, message.printMessages());
                                break;
                            case 2:
                                JOptionPane.showMessageDialog(null, "Message disregarded.");
                                break;
                            case 3:
                                message.storeMessage();
                                JOptionPane.showMessageDialog(null, "Message stored.");
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Invalid option.");
                        }
                    }
                    break;

                case "2":
                    if (sentMessages.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No messages have been sent yet.");
                    } else {
                        StringBuilder allMessages = new StringBuilder();
                        for (Message msg : sentMessages) {
                            allMessages.append(msg.printMessages()).append("\n\n");
                        }
                        JOptionPane.showMessageDialog(null, allMessages.toString(), "Recently Sent Messages", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;

                case "3":
                    JOptionPane.showMessageDialog(null, "Goodbye!", "Exit", JOptionPane.INFORMATION_MESSAGE);
                    running = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }
    }
}
