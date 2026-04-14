package com.plurasight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        String fullName = getName(myScanner);
        LocalDate userDate = getDate(myScanner);
        int ticketAmount = getTickets(myScanner);


    }
    public static String getName(Scanner scanner){
        System.out.print("Please Enter your name: ");
        String name = scanner.nextLine();
        return name;
    }

    public static LocalDate getDate(Scanner scanner){
        System.out.print("What date will you be coming (MM/dd/yyyy): ");
        String date = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate userDate = LocalDate.parse(date, formatter);
        return userDate;
    }

    public static Integer getTickets(Scanner scanner) {
        System.out.print("How many tickets would you like? ");
        int ticketsPurchased = scanner.nextInt();
        return ticketsPurchased;
    }




}
