/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

/**
 *
 * @author USER
 */
import java.io.IOException;
import java.util.*;
import static oopassignment.BootsDo.*;
import java.util.ArrayList;

public class login_Menu {

    static int check;
    private static String Cashier;
    
    public static String getCashier(){
        return Cashier;
    }
    

    public static void login() {
        int opt1 = 0;
        do {

            System.out.println("""
                               
                               LOGIN
                               1. Manager
                               2. Staff
                               3. Exit
                               """);
            System.out.print("Option > ");
            try {
                opt1 = input.nextInt();
                input.nextLine();

                switch (opt1) {
                    case 1 -> {
                        clearJavaConsoleScreen();
                        login_Menu.managerLogin();
                        clearJavaConsoleScreen();
                    }
                    case 2 -> {
                        clearJavaConsoleScreen();
                        login_Menu.staffLogin();
                        clearJavaConsoleScreen();
                    }
                    case 3 ->
                        System.exit(0);
                    default -> {
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 to 3 !!!" + ANSI_BLACK);
                    }
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (opt1 != 3);
    }

    public static void Menu() {
        if (login_Menu.check == 1) {
            int opt = 0;
            //manager menu
            do {
                System.out.println("""
                               
                               MAIN MENU
                               1. Order
                               2. Stock
                               3. Employee
                               4. Member
                               5. Report
                               6. Log out
                               """);
                System.out.print("Option > ");
                try {
                    opt = input.nextInt();
                    input.nextLine();

                    switch (opt) {
                        case 1 ->
                            //orderModule();
                            orderMenu();
                        case 2 ->
                            //stockModule();
                            stockMenu();
                        case 3 -> {
                            clearJavaConsoleScreen();
                            Manager.EmployeeMenu();
                            clearJavaConsoleScreen();
                        }
                        case 4 -> {
                            clearJavaConsoleScreen();
                            Member.MemberMenu();
                            clearJavaConsoleScreen();
                        }
                        case 5 -> {
                            //reportModule();
                            clearJavaConsoleScreen();
                            Report.ReportMenu();
                            clearJavaConsoleScreen();
                        }
                        case 6 -> {
                            login();
                        }
                        default ->
                            System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 6 !!!" + ANSI_BLACK);
                    }
                } catch (Exception ex) {
                    input.nextLine();
                    System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                }

            } while (opt != 6);
        } else if (login_Menu.check == 2) {
            int opt = 0;
            //staff menu
            do {
                System.out.println("""
                           
                               MAIN MENU
                               1. Order
                               2. Stock
                               3. Member
                               4. Log out
                               """);
                System.out.print("Option > ");
                try {
                    opt = input.nextInt();
                    input.nextLine();

                    switch (opt) {
                        case 1 ->
                            //orderModule();
                            orderMenu();
                        case 2 ->
                            //stockModule();
                            stockMenu();
                        case 3 -> {
                            clearJavaConsoleScreen();
                            Member.MemberMenu();
                            clearJavaConsoleScreen();
                        }
                        case 4 -> {
                            login();
                        }
                        default ->
                            System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 4 !!!" + ANSI_BLACK);
                    }
                } catch (Exception ex) {
                    input.nextLine();
                    System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                }
            } while (opt != 4);
        }
    }

    public static void managerLogin() {
        Map<String, String[]> managerData = Manager.readFile();
        boolean isValid = false;
        do {
            System.out.println("\nManager Login");
            for (int i = 0; i < 25; i++) {
                System.out.print("-");
            }
            System.out.print("\nId : ");
            String id = input.nextLine();
            System.out.print("Password : ");
            String password = input.nextLine();

            if (managerData.containsKey(id)) {
                String[] managerInfo = managerData.get(id);
                String storedPassword = managerInfo[2];
                if (password.equals(storedPassword)) {
                    String managerName = managerInfo[1];
                    isValid = true;
                    clearJavaConsoleScreen();
                    System.out.printf("\nHi, %s \n", managerName);
                    Cashier = "Manager";
                } else {
                    System.out.println(ANSI_RED + "\nIncorrect password !!!" + ANSI_BLACK);
                }
            } else {
                System.out.println(ANSI_RED + "\nManager with the provided ID does not exist !!!" + ANSI_BLACK);
            }

            char YorN;
            if (isValid == false) {
                do {
                    System.out.print("Continue Manager Login (Y/N)?  ");
                    YorN = Character.toUpperCase(input.next().charAt(0));
                    input.nextLine();
                    if (YorN != 'Y' && YorN != 'N') {
                        System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                    } else if (YorN == 'N') {
                        clearJavaConsoleScreen();
                        login();
                    }

                } while (YorN != 'Y' && YorN != 'N');
            }
        } while (isValid == false);
        check = 1;
        login_Menu.Menu();
    }

    public static void staffLogin() {
        Map<String, String[]> staffData = Staff.readFile();
        boolean isValid = false;
        do {
            System.out.println("\nStaff Login");
            for (int i = 0; i < 25; i++) {
                System.out.print("-");
            }
            System.out.print("\nId : ");
            String id = input.nextLine();
            System.out.print("Password : ");
            String password = input.nextLine();
            if (staffData.containsKey(id)) {
                String[] staffInfo = staffData.get(id);
                String storedPassword = staffInfo[2];
                if (password.equals(storedPassword)) {
                    String staffName = staffInfo[1];
                    isValid = true;
                    clearJavaConsoleScreen();
                    System.out.printf("\nHi, %s \n", staffName);
                    Cashier = "Staff";
                } else {
                    System.out.println(ANSI_RED + "\nIncorrect password !!!" + ANSI_BLACK);
                }
            } else {
                System.out.println(ANSI_RED + "\nStaff with the provided ID does not exist !!!" + ANSI_BLACK);
            }

            char YorN;
            if (isValid == false) {
                do {
                    System.out.print("Continue Staff Login (Y/N)? ");
                    YorN = Character.toUpperCase(input.next().charAt(0));
                    input.nextLine();
                    if (YorN != 'Y' && YorN != 'N') {
                        System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                    } else if (YorN == 'N') {
                        clearJavaConsoleScreen();
                        login();
                    }

                } while (YorN != 'Y' && YorN != 'N');
            }
        } while (isValid == false);
        check = 2;
        login_Menu.Menu();
    }

    public static void orderMenu() throws IOException {
        ArrayList<Product> clothes = ReadFile.readProduct("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt", "Clothes");
        ArrayList<Product> pants = ReadFile.readProduct("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt", "Pants");
        ArrayList<Product> shoes = ReadFile.readProduct("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt", "Shoes");
        ArrayList<Product> allp = new ArrayList<>();
        String sltCategory = null;
        int choice;
        do {
            System.out.println("=========================Categories======================");
            System.out.println("1 = Clothes");
            System.out.println("2 = Pants");
            System.out.println("3 = Shoes");
            System.out.println("4 = All Product");
            System.out.println("5 = Return to Main Menu");
            System.out.println("=========================================================");
            System.out.print("Enter a category :");
            choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1 ->
                    sltCategory = "Clothes";
                case 2 ->
                    sltCategory = "Pants";
                case 3 ->
                    sltCategory = "Shoes";
                case 4 ->
                    sltCategory = "All";
                case 5 ->
                {
                    clearJavaConsoleScreen();
                    Menu();
                }
                default ->
                    System.out.println("Please enter a valid category!");
            }
        } while (choice < 1 || choice > 5);
        
        if(choice != 5){
            System.out.println("\nCategory :" + sltCategory + "\n");
        }
        
        if ("Clothes".equalsIgnoreCase(sltCategory)) {
            if (!clothes.isEmpty()) {
                for (Product product : clothes) {
                    System.out.println(product);
                }
                Order.inputOrder(sltCategory, clothes);//inputOrderClothes(sltCategory, clothes);
            } else {
                System.out.println("No products found in the clothes!");
            }
        } else if ("Pants".equalsIgnoreCase(sltCategory)) {
            if (!pants.isEmpty()) {
                for (Product product : pants) {
                    System.out.println(product);
                }
                Order.inputOrder(sltCategory, pants);
            } else {
                System.out.println("No products found in the pants!");
            }
        } else if ("Shoes".equalsIgnoreCase(sltCategory)) {
            if (!shoes.isEmpty()) {
                for (Product product : shoes) {
                    System.out.println(product);
                }
                Order.inputOrder(sltCategory, shoes);
            } else {
                System.out.println("No products found in the shoes!");
            }
        } else if ("All".equalsIgnoreCase(sltCategory)) {
            allp.addAll(clothes);
            allp.addAll(pants);
            allp.addAll(shoes);
            if (!allp.isEmpty()) {
                for (Product product : allp) {
                    System.out.println(product);
                }
                Order.inputOrder(sltCategory, allp);
            } else {
                System.out.println("No product at all!!");
            }
        }
    }

    public static void stockMenu() throws IOException {
        int choice2 = 0;
        do {
            System.out.println("=================");
            System.out.println("1 = Add New Product");
            System.out.println("2 = Delete Product");
            System.out.println("3 = Replenish Stock");
            System.out.println("4 = Display Stock");
            System.out.println("5 = Return to Main Menu");
            System.out.print("Enter choice :");
            try {
                choice2 = input.nextInt();
                input.nextLine();
                switch (choice2) {
                    case 1 ->
                        Product.addProduct();
                    case 2 ->
                        Product.deleteProduct();
                    case 3 ->
                        Stock.addStockQty();
                    case 4 ->
                        Stock.displayStock();
                    case 5 -> {
                        clearJavaConsoleScreen();
                        break;
                    }
                    default -> {
                        System.out.println("Invalid input, please enter a number between 1 and 5");
                    }
                }
            } catch (Exception exp) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
            }
        } while (choice2 != 5);

    }
}
