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
import java.util.LinkedHashMap;
import java.util.Scanner;
import static oopassignment.BootsDo.*;
import static oopassignment.Member.getMemberId;

/**
 *
 * @author TANJIANQUAN
 */
public class Purchase {

    private static final String TRECORD_FILE = "Transaction.txt";
    private double balance;
    private String purchaseMtd;

    private String id;

    public Purchase(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
    // private double subttlamt = Order.getSubttlamt();

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getPurchaseMtd() {
        return purchaseMtd;
    }

    public void setPurchaseMtd(String purchaseMtd) {
        this.purchaseMtd = purchaseMtd;
    }

    public static void writeFile(Manager manager) {
        try (FileWriter fileWriter = new FileWriter(TRECORD_FILE, true)) {
            String formattedManager = manager.getId() + "|" + manager.getName() + "|" + manager.getPassword() + "\n";
            fileWriter.write(formattedManager);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Unable open manager file !!!");
        }
    }

    public static LinkedHashMap<String, String[]> readFile() {
        LinkedHashMap<String, String[]> managerMap = new LinkedHashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(TRECORD_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2]};
                    managerMap.put(key, values);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Unable to open manager file !!!");
            e.printStackTrace();
        }
        return managerMap;
    }

    static String memberIc = null;

    public static void confirmMember() throws IOException {
        char isMember;
        boolean memberExists;
        do {
            System.out.print("Member ? ( y = yes / n = no ) : ");
            isMember = Character.toUpperCase(input.next().charAt(0));
            input.nextLine();
            if (isMember == 'Y') {
                System.out.print("Enter member ic : ");
                memberIc = input.nextLine();
                memberExists = Member.cmpMemberIc(memberIc);
                if (memberExists) {
                    String memberId = Member.getMemberId(memberIc);
                    Customer newCust = new Customer(memberId);
                    Customer.writeFile(newCust);
                    MemberPurchase();
                } else {
                    System.out.println(ANSI_RED + "This customer are not a member !!!" + ANSI_BLACK);
                    promote();
                }
            } else if (isMember == 'N') {
                promote();
            } else {
                System.out.print(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
            }
        } while (isMember != 'Y' && isMember != 'N');

    }

    public static void promote() throws IOException {
        char regMember;
        boolean isValid;
        do {
            System.out.print("Want to become member ? ( y = yes / n = no ) : ");
            regMember = Character.toUpperCase(input.next().charAt(0));
            input.nextLine();
            if (regMember == 'Y') {
                do {
                    System.out.print("Enter member ic : ");
                    memberIc = input.nextLine();
                    isValid = Member.validateIC(memberIc);
                } while (!isValid);
                if (Member.duplicateIC(memberIc) == true) {
                    String memberId = getMemberId(memberIc);
                    Customer newCust = new Customer(memberId);
                    Customer.writeFile(newCust);
                    System.out.println("Automaticaly treat it as a member");
                } else {
                    Member.register(memberIc);
                }
                MemberPurchase();
            } else if (regMember == 'N') {
                Customer newCust = new Customer();
                Customer.writeFile(newCust);
                CustomerPurchase();
            } else {
                System.out.println("Invalid please enter again...");
            }
        } while (regMember != 'Y' && regMember != 'N');
    }

    public static void MemberPurchase() throws IOException {
        int choice = 0;
        int check = 0;
        do {
            System.out.println("""
                               
                               Please select purchase method
                               -----------------------------
                               1 = D-Wallet
                               2 = Cash
                               -----------------------------
                               """);
            System.out.print("Enter your choice : ");
            try {
                choice = input.nextInt();
                input.nextLine();
                switch (choice) {
                    case 1 -> {
                        check = 1;
                        Order.updatedTransactionFile(check);
                    }
                    case 2 -> {
                        check = 0;
                        Order.updatedTransactionFile(check);
                    }
                    default ->
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 2" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (choice != 1 && choice != 2);

    }

    public static void CustomerPurchase() throws IOException {
        int check = 0;
        Order.updatedTransactionFile(check);
    }

}
