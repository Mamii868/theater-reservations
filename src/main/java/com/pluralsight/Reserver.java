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

        System.out.println("Enter what date will you be coming (MM/dd/yyyy): ");
        String rawDate = scanner.nextLine();

        System.out.println("Enter how many tickets you would like: ");
        int ticketAmount = scanner.nextInt();

        LocalDate formattedDate = parseDate(rawDate);
    }

    public static LocalDate parseDate(String rawDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return LocalDate.parse(rawDate, formatter);
    }

    public static void displayReservation(String userName) {

    }
}
