/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

/**
 *
 * @author USER
 */
import java.io.*;
import java.util.*;
import static oopassignment.BootsDo.*;

public class Report {

    private static final String TRANSACTION_FILE = "Transaction.txt";

    public static void ReportMenu() {
        int opt = 0;
        do {
            System.out.println("""
                               
                               Report Menu
                               1. Employee salary
                               2. Customer purchase record
                               3. Sales
                               4. Return to Main Menu
                               """);
            System.out.print("Opt > ");
            try {
                opt = input.nextInt();
                input.nextLine();

                switch (opt) {
                    case 1 ->
                        employeeSalary();
                    case 2 ->
                        customerPurchaseRecord();
                    case 3 -> {
                        Sales();
                    }
                    case 4 -> {
                        break;
                    }
                    default ->
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3 !!!" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (opt != 4);
    }

    public static void employeeSalary() {
        int opt = 0;
        do {
            System.out.println("""
                               
                               Employee Salary Report
                               1. Manager
                               2. Staff
                               3. Return to Report Menu
                               """);
            System.out.print("Opt > ");
            try {
                opt = input.nextInt();
                input.nextLine();

                switch (opt) {
                    case 1 ->
                        ManagerSalaryReport();
                    case 2 ->
                        StaffSalaryReport();
                    case 3 -> {
                        break;
                    }
                    default ->
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3 !!!" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (opt != 3);
    }

    public static void ManagerSalaryReport() {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        double startSalary = 0;
        double endSalary = 0;
        int count = 0;
        System.out.println("Range of manager salary");
        do {
            System.out.print("Starting salary > ");
            try {
                startSalary = input.nextDouble();

                if (startSalary < 0) {
                    System.out.println(ANSI_RED + "Invalid input, please enter a positive integer" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
            }
        } while (startSalary < 0);

        do {
            System.out.print("End of Salary > ");
            try {
                endSalary = input.nextDouble();

                if (endSalary <= startSalary) {
                    System.out.println(ANSI_RED + "Invalid input, end of salary cannot less than start salary" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
            }
        } while (endSalary <= startSalary);

        System.out.printf("\n\n\tManager Salary between %.2f and %.2f\n", startSalary, endSalary);
        System.out.printf("\n%s\t\t%s\t\t\t%s\n", "Id", "Name", "Salary");
        for (int i = 0; i < 60; i++) {
            System.out.print("-");
        }
        System.out.println("");
        for (Map.Entry<String, String[]> entry : managerData.entrySet()) {
            String value = entry.getValue()[3];
            Double MapSalary = Double.parseDouble(value);
            if (MapSalary >= startSalary && MapSalary <= endSalary) {
                System.out.println(entry.getKey() + "\t\t" + entry.getValue()[1] + "\t\t" + entry.getValue()[3]);
                count++;
            }
        }
        System.out.printf("\n%d record founded.\n\n", count);

    }

    public static void StaffSalaryReport() {
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        double startSalary = 0;
        double endSalary = 0;
        int count = 0;
        System.out.println("Range of staff salary");
        do {
            System.out.print("Starting salary > ");
            try {
                startSalary = input.nextDouble();

                if (startSalary < 0) {
                    System.out.println(ANSI_RED + "Invalid input, please enter a positive integer" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
            }
        } while (startSalary < 0);

        do {
            System.out.print("End of Salary > ");
            try {
                endSalary = input.nextDouble();

                if (endSalary <= startSalary) {
                    System.out.println(ANSI_RED + "Invalid input, end of salary cannot less than start salary" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
            }
        } while (endSalary <= startSalary);

        System.out.printf("\n\n\tStaff Salary between %.2f and %.2f\n", startSalary, endSalary);
        System.out.printf("\n%s\t\t%s\t\t\t%s\n", "Id", "Name", "Salary");
        for (int i = 0; i < 60; i++) {
            System.out.print("-");
        }
        System.out.println("");
        for (Map.Entry<String, String[]> entry : staffData.entrySet()) {
            String value = entry.getValue()[4];
            Double MapSalary = Double.parseDouble(value);
            if (MapSalary >= startSalary && MapSalary <= endSalary) {
                System.out.println(entry.getKey() + "\t\t" + entry.getValue()[1] + "\t\t" + entry.getValue()[4]);
                count++;
            }
        }
        System.out.printf("\n%d record founded.\n\n", count);
    }

    public static void customerPurchaseRecord() {
        int opt = 0;
        do {
            System.out.println("""
                               
                               Customer Purchase Record Report
                               1. Member IC
                               2. Customer ID
                               3. Return to Report Menu
                               """);
            System.out.print("Opt > ");
            try {
                opt = input.nextInt();
                input.nextLine();

                switch (opt) {
                    case 1 ->
                        MemberPurchasedRecord();
                    case 2 ->
                        CustomerPurchasedRecord();
                    case 3 -> {
                        break;
                    }
                    default ->
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3 !!!" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (opt != 3);
    }

    public static void MemberPurchasedRecord() {
        LinkedHashMap<String, String[]> memberData = Member.readFile();
        LinkedHashMap<String, String[]> customerData = Customer.readFile();
        LinkedHashMap<String, String[]> transactionData = TransactionReadFile();
        ArrayList<String> CustList = new ArrayList<>();
        ArrayList<String> DateList = new ArrayList<>();
        String ic;
        int check = 0;
        String memberID = null;
        do {
            System.out.printf("Please enter the member IC > ");
            ic = input.nextLine();

            for (Map.Entry<String, String[]> entry : memberData.entrySet()) {
                String value = entry.getValue()[1];
                if (value.equals(ic)) {
                    check = 1;
                    memberID = entry.getKey();

                }
            }
        } while (check == 0);

        String customerID;
        String date;
        for (Map.Entry<String, String[]> entry : customerData.entrySet()) {
            String value = entry.getValue()[1];
            if (value.equals(memberID)) {
                customerID = entry.getKey();
                date = entry.getValue()[2];
                CustList.add(customerID);
                //DateList.add(date); 
            }
        }

        int k = 0;
        String desc = null;
        System.out.printf("\n\n\tItem Purchased by Member : %s", memberID);
        System.out.printf("\n\n%-30s %-10s %s\n", "Product Description", "Size", "Quantity");
        for (int i = 0; i < 60; i++) {
            System.out.print("-");
        }
        System.out.println("");
        for (int i = 0; i < CustList.size(); i++) {
            /*String firstDate = DateList.get(k);
            System.out.print(firstDate + "\t");
            k++;*/
            String custID = CustList.get(i);
            for (Map.Entry<String, String[]> entry : transactionData.entrySet()) {
                String tempID = entry.getKey();
                if (custID.equals(tempID)) {
                    char firstChar = entry.getValue()[1].charAt(0);
                    if (firstChar == 'C') {
                        Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt";
                        LinkedHashMap<String, String[]> clothesMap = Product.readFile();
                        for (Map.Entry<String, String[]> clothes : clothesMap.entrySet()) {
                            if (clothes.getKey().equals(entry.getValue()[1])) {
                                desc = clothes.getValue()[1];
                            }
                        }
                    } else if (firstChar == 'P') {
                        Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt";
                        LinkedHashMap<String, String[]> pantsMap = Product.readFile();
                        for (Map.Entry<String, String[]> pants : pantsMap.entrySet()) {
                            if (pants.getKey().equals(entry.getValue()[1])) {
                                desc = pants.getValue()[1];
                            }
                        }
                    } else if (firstChar == 'S') {
                        Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt";
                        LinkedHashMap<String, String[]> shoesMap = Product.readFile();
                        for (Map.Entry<String, String[]> shoes : shoesMap.entrySet()) {
                            if (shoes.getKey().equals(entry.getValue()[1])) {
                                desc = shoes.getValue()[1];
                            }
                        }
                    }
                    System.out.printf("%-30s %-10s %3s\n", desc, entry.getValue()[2], entry.getValue()[3]);
                }
            }
        }
        System.out.println("");
    }

    public static void CustomerPurchasedRecord() {
        LinkedHashMap<String, String[]> customerData = Customer.readFile();
        LinkedHashMap<String, String[]> transactionData = TransactionReadFile();
        String id;
        int check = 0;
        do {
            System.out.printf("Please enter the Customer ID > ");
            id = input.nextLine();

            for (Map.Entry<String, String[]> entry : customerData.entrySet()) {
                if (entry.getKey().equals(id)) {
                    check = 1;
                }
            }
        } while (check == 0);

        String desc = null;
        System.out.printf("\n\n\tItem Purchased by Customer : %s", id);
        System.out.printf("\n\n%-30s %-10s %s\n", "Product Description", "Size", "Quantity");
        for (int i = 0; i < 60; i++) {
            System.out.print("-");
        }
        System.out.println("");

        for (Map.Entry<String, String[]> entry : transactionData.entrySet()) {
            String tempID = entry.getKey();
            if (id.equals(tempID)) {
                char firstChar = entry.getValue()[1].charAt(0);
                if (firstChar == 'C') {
                    Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt";
                    LinkedHashMap<String, String[]> clothesMap = Product.readFile();
                    for (Map.Entry<String, String[]> clothes : clothesMap.entrySet()) {
                        if (clothes.getKey().equals(entry.getValue()[1])) {
                            desc = clothes.getValue()[1];
                        }
                    }
                } else if (firstChar == 'P') {
                    Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt";
                    LinkedHashMap<String, String[]> pantsMap = Product.readFile();
                    for (Map.Entry<String, String[]> pants : pantsMap.entrySet()) {
                        if (pants.getKey().equals(entry.getValue()[1])) {
                            desc = pants.getValue()[1];
                        }
                    }
                } else if (firstChar == 'S') {
                    Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt";
                    LinkedHashMap<String, String[]> shoesMap = Product.readFile();
                    for (Map.Entry<String, String[]> shoes : shoesMap.entrySet()) {
                        if (shoes.getKey().equals(entry.getValue()[1])) {
                            desc = shoes.getValue()[1];
                        }
                    }
                }
                System.out.printf("%-30s %-10s %3s\n", desc, entry.getValue()[2], entry.getValue()[3]);
            }
        }

        System.out.println("");
    }

    public static LinkedHashMap<String, String[]> TransactionReadFile() {
        LinkedHashMap<String, String[]> transactionMap = new LinkedHashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(TRANSACTION_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2], parts[3]};
                    transactionMap.put(key, values);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Unable to open member file !!!");
            e.printStackTrace();
        }
        return transactionMap;
    }

    public static void Sales() {
        LinkedHashMap<String, String[]> transactionData = TransactionReadFile();

        System.out.println("\n\n\t\t\tTotal Sales Report\n");
        System.out.printf("%15s      %-10s %-10s      %-10s\n", "Product ID", "Size", "Quantity","Price");
        for (int i = 0; i < 65; i++) {
            System.out.print("-");
        }
        int ttlqty = 0;
        double price = 0;
        double ttlPrice = 0;
        double allPrice = 0;
        System.out.println("");
        for (Map.Entry<String, String[]> entry : transactionData.entrySet()) {
            char firstChar = entry.getValue()[1].charAt(0);
            if (firstChar == 'C') {
                Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt";
                LinkedHashMap<String, String[]> clothesMap = Product.readFile();
                for (Map.Entry<String, String[]> clothes : clothesMap.entrySet()) {
                    if (clothes.getKey().equals(entry.getValue()[1])) {
                        double temp = Double.parseDouble(clothes.getValue()[2]);
                        price = temp;
                    }
                }
            } else if (firstChar == 'P') {
                Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt";
                LinkedHashMap<String, String[]> pantsMap = Product.readFile();
                for (Map.Entry<String, String[]> pants : pantsMap.entrySet()) {
                    if (pants.getKey().equals(entry.getValue()[1])) {
                        double temp = Double.parseDouble(pants.getValue()[2]);
                        price = temp;
                    }
                }
            } else if (firstChar == 'S') {
                Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt";
                LinkedHashMap<String, String[]> shoesMap = Product.readFile();
                for (Map.Entry<String, String[]> shoes : shoesMap.entrySet()) {
                    if (shoes.getKey().equals(entry.getValue()[1])) {
                        double temp = Double.parseDouble(shoes.getValue()[2]);
                        price = temp;
                    }
                }
            }
            int tempQty = Integer.parseInt(entry.getValue()[3]);
            ttlPrice = (price * tempQty);
            allPrice += ttlPrice;
            System.out.printf("%10s           %-10s      %-6s %9.2f\n", entry.getValue()[1], entry.getValue()[2], entry.getValue()[3],ttlPrice);
            int temp = Integer.parseInt(entry.getValue()[3]);
            ttlqty += temp;
        }
        for (int i = 0; i < 65; i++) {
            System.out.print("-");
        }
        System.out.printf("\n     Total : \t\t\t     %d\t     RM%.2f\n", ttlqty,allPrice);
    }
}
