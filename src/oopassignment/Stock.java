/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 *
 * @author TANJIANQUAN
 */
public class Stock {

    public static final ArrayList<String> productIDList = Order.getStockProductIDs();
    public static final ArrayList<String> sizeList = Order.getStockSizes();
    public static final ArrayList<Integer> qtyList = Order.getStockQtys();

    public static void displayStock() throws IOException {
        productIDList.clear();
        sizeList.clear();
        qtyList.clear();
        Order.readStockFile();
        // Get the current time

        LocalTime currentTime = LocalTime.now();

        // Define a formatter for displaying the time in a specific format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Format and print the current time
        String formattedTime = currentTime.format(formatter);

        System.out.println(
                "==========================Stock Details=======================");
        System.out.printf(
                "%-15s %-15s %-15s\n", "ProductID", "Size", "Quantity");
        System.out.println(
                "Date: " + formattedTime);
        for (int i = 0;
                i < productIDList.size();
                i++) {
            System.out.printf("%-15s %-15s %-15s\n", productIDList.get(i), sizeList.get(i), qtyList.get(i));
        }
        productIDList.clear();
        sizeList.clear();
        qtyList.clear();

    }

    public static void addStockQty() throws IOException {

        Scanner input = new Scanner(System.in);

        displayStock();
        Order.readStockFile();

        String productID;
        String size;
        char yesno;
        char continueYesno;
        int qty = 0;
        do {

            do {
                System.out.print("\nEnter product ID :");
                productID = input.nextLine();
                if (!productIDList.contains(productID)) {
                    System.err.print("\nProduct ID not found in the stock !\n");
                }
            } while (!productIDList.contains(productID));

            ArrayList<String> availableSizes = new ArrayList<>();
            for (int i = 0; i < productIDList.size(); i++) {
                if (productIDList.get(i).equals(productID)) {
                    availableSizes.add(sizeList.get(i));
                }
            }
            do {
                System.out.println("Available sizes for " + productID + ": " + availableSizes);
                System.out.print("Enter size of " + productID + ": ");
                size = input.nextLine();
                size = size.toUpperCase();

                if (!availableSizes.contains(size)) {
                    System.err.println("\nThe size is not available!\n");
                }
            } while (!availableSizes.contains(size));

            do {
                try {
                    System.out.print("Enter quantity to add: ");
                    qty = input.nextInt();
                    input.nextLine(); // Consume the newline character

                    if (qty < 0) {
                        System.err.println("Invalid quantity! Please enter a positive quantity.");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.err.println("Invalid input! Please enter a valid integer quantity.");
                    input.nextLine(); // Consume the invalid input
                }
            } while (qty < 0);

            // Update the stock quantity
            for (int i = 0; i < productIDList.size(); i++) {
                if (productIDList.get(i).equals(productID) && sizeList.get(i).equals(size)) {
                    int currentQty = qtyList.get(i);
                    qtyList.set(i, currentQty + qty);
                    break;
                }
            }

            // Call updatedStockData to write the updated information to the file
            do {
                System.out.print("\nConfirm to add " + productID + " , " + size + " , " + qty + " ? (Y = Yes|| N = No) :");
                yesno = Character.toUpperCase(input.next().charAt(0));
                input.nextLine();
                switch (yesno) {
                    case 'Y' -> {
                        Order.updatedStockData(productIDList, sizeList, qtyList);
                        System.out.println("Add product successful !");
                        productIDList.clear();
                        sizeList.clear();
                        qtyList.clear();
                    }
                    case 'N' -> {
                        productIDList.clear();
                        sizeList.clear();
                        qtyList.clear();
                        System.out.println("Cancel add product successful!");
                    }
                    default ->
                        System.err.println("Please enter Y or N !");
                }
            } while (yesno != 'Y' && yesno != 'N');

            do {
                System.out.print("Do you want to continue to added stock ? (Y = Yes || N = No) :");
                continueYesno = Character.toUpperCase(input.next().charAt(0));
                input.nextLine();
                if (continueYesno != 'Y' && continueYesno != 'N') {
                    System.out.println("Please enter Y or N!");
                }
            } while (continueYesno != 'Y' && continueYesno != 'N');

        } while (continueYesno == 'Y');
    }

    public static void deleteStock(String productID) throws IOException {
        ArrayList<Integer> stockToRemove = new ArrayList<>();
        Order.readStockFile();

        for (int i = 0; i < productIDList.size(); i++) {
            if (productIDList.get(i).equals(productID)) {
                stockToRemove.add(i);
            }
        }

        for (int i = stockToRemove.size() - 1; i >= 0; i--) {
            int index = stockToRemove.get(i);
            productIDList.remove(index);
            sizeList.remove(index);
            qtyList.remove(index);
        }

        Order.updatedStockData(productIDList, sizeList, qtyList);
        System.out.println("Delete product stock successful");
        productIDList.clear();
        sizeList.clear();
        qtyList.clear();
    }

}
