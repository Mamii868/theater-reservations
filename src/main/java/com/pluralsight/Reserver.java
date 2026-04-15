package com.pluralsight;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Reserver {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Please enter your name: ");
        String userName = scanner.nextLine();

        System.out.print("Enter what date will you be coming (MM/dd/yyyy): ");
        String rawDate = scanner.nextLine();

        System.out.print("Enter how many tickets you would like: ");
        int ticketAmount = scanner.nextInt();

        LocalDate formattedDate = parseDate(rawDate);
        displayReservation(userName, formattedDate, ticketAmount);
    }

    public static LocalDate parseDate(String rawDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return LocalDate.parse(rawDate, formatter);
    }

    public static void displayReservation(String userName, LocalDate date, int ticketAmount) {
        String[] nameArray = userName.split(" ");

        System.out.println(ticketAmount + (ticketAmount == 1 ? " ticket" : " tickets") + " reserved for " + date + " under " + nameArray[1] + ", " + nameArray[0]);
    }
}
