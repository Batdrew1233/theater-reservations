package com.plurasight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        // Call FullName Static Method
        String fullName = getName(myScanner);

        //Get first and last name
        int index;
        index = fullName.indexOf(" ");
        String firstName = fullName.substring(0,index);
        String lastName = fullName.substring(index + 1);

        // Call User Date Static Method
        LocalDate userDate = getDate(myScanner);

        // format to yyyy-MM-dd
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = userDate.format(outputFormatter);

        // Call Ticket Amount Static Method
        int ticketAmount = getTickets(myScanner);


        // If statement for tickets or ticket
        if(ticketAmount == 1){
            System.out.println("\n" + ticketAmount + " ticket reserved for " + formattedDate + " under " + lastName + ", " + firstName);
        }else{
            System.out.println("\n" + ticketAmount + " tickets reserved for " + formattedDate + " under " + lastName + ", " + firstName);
        }

        myScanner.close();






    }
    public static String getName(Scanner scanner){
        System.out.print("Please Enter your name: ");
        String name = scanner.nextLine();
        return name;
    }

    public static LocalDate getDate(Scanner scanner){
        System.out.print("What date will you be coming (MM/dd/yyyy): ");
        String date = scanner.nextLine();
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate userDate = LocalDate.parse(date, inputFormatter);
        return userDate;
    }

    public static Integer getTickets(Scanner scanner) {
        System.out.print("How many tickets would you like? ");
        int ticketsPurchased = scanner.nextInt();
        return ticketsPurchased;
    }




}
