/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

import java.io.*;
import java.util.*;
import static oopassignment.BootsDo.*;
import java.time.*;
import java.time.temporal.ChronoField;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author TANJIANQUAN
 */
public class Order {

    private static double subttlamt;

    public static double getSubttlamt() {
        return subttlamt;
    }
    //customer purchase for product id, size,qty, and stored the prodPrice for the subtotal
    private static final ArrayList<String> prodIDList = new ArrayList<>();
    private static final ArrayList<String> descList = new ArrayList<>();
    private static final ArrayList<String> sizeList = new ArrayList<>();
    private static final ArrayList<Integer> qtyList = new ArrayList<>();
    private static final ArrayList<Double> prodPrice = new ArrayList<>();

    private static final ArrayList<String> record = new ArrayList<>();
    private static int recordSize;

    //stock file stored the product id, size, and quantity
    private static final ArrayList<String> stockProductIDs = new ArrayList<>();
    private static final ArrayList<String> stockSizes = new ArrayList<>();
    private static final ArrayList<Integer> stockQtys = new ArrayList<>();

    public static ArrayList<String> getProdIDList() {
        return prodIDList;
    }

    public static ArrayList<String> getSizeList() {
        return sizeList;
    }

    public static ArrayList<Integer> getQtyList() {
        return qtyList;
    }

    public static ArrayList<String> getStockProductIDs() {
        return stockProductIDs;
    }

    public static ArrayList<String> getStockSizes() {
        return stockSizes;
    }

    public static ArrayList<Integer> getStockQtys() {
        return stockQtys;
    }

    public static void addOrderDetails(String prodID, String size, int qty) {
        prodIDList.add(prodID);
        sizeList.add(size);
        qtyList.add(qty);
    }

    public static void inputOrder(String sltCategory, ArrayList<Product> userinput) throws IOException {

        if (sltCategory.equalsIgnoreCase("clothes")) {
            ArrayList<Product> clothes = new ArrayList<>(userinput);
            String printSize = "S-XXL :";
            check(sltCategory, clothes, printSize);

        } else if (sltCategory.equalsIgnoreCase("pants")) {
            ArrayList<Product> pants = new ArrayList<>(userinput);
            String printSize = "S-XXL :";
            check(sltCategory, pants, printSize);

        } else if (sltCategory.equalsIgnoreCase("shoes")) {
            ArrayList<Product> shoes = new ArrayList<>(userinput);
            String printSize = "32-42 (Even Number) :";

            check(sltCategory, shoes, printSize);
        } else if (sltCategory.equalsIgnoreCase("All")) {
            ArrayList<Product> allp = new ArrayList<>(userinput);

            String printSize = "Shoes [32-42] Clothes & Pants [S-XXL] :";
            check(sltCategory, allp, printSize);
        }
    }

    public static void editOrder(String inputProdID, String sltCategory) throws IOException {
        Scanner input = new Scanner(System.in);
        String[] validSizesCP = {"S", "M", "L", "XL", "XXL"};
        String[] validSizedShoes = {"32", "34", "36", "38", "40", "42"};
        int editedItem;
        String prodID;
        int oriqty;
        String orisizes;
        String newSize;
        int choice;
        int newQty;
        char yesno;
        boolean validSized = false;
        do {
            do {
                System.out.print("Please select the order of item that you would like to modify : ");
                editedItem = input.nextInt();
                String productDetails = record.get(editedItem - 1);
                String[] parts = productDetails.split("\\s+");
                oriqty = Integer.parseInt(parts[0]);
                prodID = parts[1]; // Assuming product description is at index 1
                orisizes = parts[2];

                if (editedItem <= 0 || editedItem > recordSize) {
                    System.err.println("The product does not exist !!!");
                }
            } while (editedItem <= 0 || editedItem > recordSize);

            do {
                System.out.println("Select details modified");
                System.out.println("-----------------------");
                System.out.println("1 = Size");
                System.out.println("2 = Quantity");
                System.out.println("-----------------------");
                System.out.print("Enter choice :");
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1 -> {
                        // Prompt the user to enter a new size  
                        do {
                            System.out.print("Enter new size:");
                            newSize = input.nextLine(); // Read the input and store it in newSize
                            newSize = newSize.toUpperCase();
                            if (prodID.toUpperCase().charAt(0) == 'C' || prodID.toUpperCase().charAt(0) == 'P') {
                                for (String sizes : validSizesCP) {
                                    if (newSize.equalsIgnoreCase(sizes)) {
                                        validSized = true;
                                    }
                                }
                            } else if (prodID.toUpperCase().charAt(0) == 'S') {
                                for (String sizes : validSizedShoes) {
                                    if (newSize.equalsIgnoreCase(sizes)) {
                                        validSized = true;
                                    }
                                }
                            }
                            if (validSized == false) {
                                System.out.println("The " + sltCategory + " size does not exit!");
                            }
                        } while (validSized == false);
                        System.out.println("\nYou are from " + orisizes + " to " + newSize + "\n");
                        sizeList.set(editedItem - 1, newSize);
                    }
                    case 2 -> {
                        // Prompt the user to enter a new quantity
                        System.out.print("Enter new quantity:");
                        newQty = input.nextInt(); // Read the input and store it in newQty

                        System.out.println("\nYou are from " + oriqty + " to " + newQty + "\n");
                        qtyList.set(editedItem - 1, newQty);

                    }
                    default -> // Handle invalid input
                        System.out.println("Invalid input!! Please enter 1 or 2");
                }
                Order.printOrderDetails();
            } while (choice != 1 && choice != 2);

            do {
                System.out.print("Do you want to continue edit? (Yes = Y || No = N) :");
                yesno = input.next().charAt(0);
                input.nextLine();
                yesno = Character.toUpperCase(yesno);
                if (yesno != 'Y' && yesno != 'N') {
                    System.out.println("Please enter Y or N!!!");
                }
            } while (yesno != 'Y' && yesno != 'N');
        } while (yesno == 'Y');
    }

    public static void check(String sltCategory, ArrayList<Product> checkinput, String printSize) throws IOException {

        Scanner input = new Scanner(System.in);
        String inputProdID;
        String inputSize;
        int inputQty = 0;
        String[] validSizesCP = {"S", "M", "L", "XL", "XXL"};
        String[] validSizedShoes = {"32", "34", "36", "38", "40", "42"};

        //to hold the matchingProduct for available stock then add to priceList
        Product matchingProduct = null;
        int currentQty;
        //reafStockFile first, after that can compare to do vadlidation and minus stock
        readStockFile();
        HashMap<String, Integer> stockAvailability = initializeStockAvailability();
        do {
            boolean prodFound = false;
            boolean validSized = false;
            do {
                System.out.print("\nEnter " + sltCategory + "'s product ID (R = Return to category || X = purchase) :");
                inputProdID = input.nextLine();
                inputProdID = inputProdID.toUpperCase();
                if (inputProdID.equalsIgnoreCase("R")) {
                    login_Menu.orderMenu();
                    break;
                } else if (inputProdID.equalsIgnoreCase("X")) {
                    Order.printOrderDetails();
                    char purchaseConfirm;
                    do {
                        System.out.print("Confirm purchase (Y = yes, N = No, E = edit) ?  ");
                        purchaseConfirm = Character.toUpperCase(input.next().charAt(0));
                        input.nextLine();

                        switch (purchaseConfirm) {
                            case 'Y' -> {
                                Purchase.confirmMember();
                                compareStock();
                                updatedStockData(stockProductIDs, stockSizes, stockQtys);
                                prodIDList.clear();
                                sizeList.clear();
                                qtyList.clear();
                                prodPrice.clear();
                                login_Menu.Menu();
                            }
                            case 'N' -> {
                                prodIDList.clear();
                                sizeList.clear();
                                qtyList.clear();
                                System.out.println("\nCancel Successful! Thank You !\n");
                                login_Menu.orderMenu();
                            }
                            case 'E' -> {
                                Order.printOrderDetails();
                                editOrder(inputProdID, sltCategory);
                                Purchase.confirmMember();
                                compareStock();
                                updatedStockData(stockProductIDs, stockSizes, stockQtys);
                                prodIDList.clear();
                                sizeList.clear();
                                qtyList.clear();
                                prodPrice.clear();
                                login_Menu.Menu();
                            }
                            default -> {
                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                            }
                        }
                    } while (purchaseConfirm != 'Y' && purchaseConfirm != 'N' && purchaseConfirm != 'E');
                }
                for (Product product : checkinput) {
                    if (inputProdID.equalsIgnoreCase(product.getProductID()) || inputProdID.equalsIgnoreCase("X")) {
                        prodFound = true;
                        matchingProduct = product; // Store the matching product
                        break;
                    }
                }
                if (prodFound == false) {
                    System.out.println("The " + sltCategory + " product ID does not exit !");
                }
            } while (prodFound == false);
            do {
                System.out.print("Enter size :");
                inputSize = input.nextLine();
                inputSize = inputSize.toUpperCase();
                if (inputProdID.toUpperCase().charAt(0) == 'C' || inputProdID.toUpperCase().charAt(0) == 'P') {
                    for (String sizes : validSizesCP) {
                        if (inputSize.equalsIgnoreCase(sizes)) {
                            validSized = true;
                        }
                    }
                } else if (inputProdID.toUpperCase().charAt(0) == 'S') {
                    for (String sizes : validSizedShoes) {
                        if (inputSize.equalsIgnoreCase(sizes)) {
                            validSized = true;
                        }
                    }
                }
                if (validSized == false) {
                    System.out.println("The " + sltCategory + " size does not exist!");
                }
            } while (validSized == false);

            // Check the current available qty
            currentQty = availableQty(inputProdID, inputSize);

            if (currentQty == 0) {
                System.err.println("\nStock sold out " + inputProdID + ", " + inputSize + "\n");
            } else {
                // Ask for quantity
                do {
                    System.out.print("Enter quantity (MAX " + currentQty + ") :");
                    inputQty = input.nextInt();
                    input.nextLine();

                    if (inputQty <= 0) {
                        System.err.println("\nInvalid quantity !!\n");
                    } else {
                        // Check stock availability based on the updated stock in stockAvailability
                        int updatedQty = stockAvailability.getOrDefault(inputProdID + inputSize, 0);
                        if (inputQty > updatedQty) {
                            System.err.println("\nNot enough stock available for " + inputProdID + ", " + inputSize + "\n");
                        } else {
                            // Update stock availability
                            stockAvailability.put(inputProdID + inputSize, updatedQty - inputQty);
                            boolean stockAvailable = updatedQty >= inputQty;

                            if (!stockAvailable) {
                                System.out.println("\nNot enough stock available for " + inputProdID + ", " + inputSize + "\n");
                            } else {
                                if (matchingProduct != null) { // Check if a matching product was found
                                    // Add order details only if stock is available
                                    Order.addOrderDetails(inputProdID, inputSize, inputQty);
                                    prodPrice.add(matchingProduct.getPrice()); // Use the matching product's price
                                }
                            }
                        }
                    }
                } while (inputQty <= 0);
            }
        } while (!inputProdID.equalsIgnoreCase("R") || !inputProdID.equalsIgnoreCase("X"));
    }

    public static HashMap<String, Integer> initializeStockAvailability() {
        HashMap<String, Integer> stockAvailability = new HashMap<>();

        // Initialize stock availability based on your stock data
        for (int i = 0; i < stockProductIDs.size(); i++) {
            String productID = stockProductIDs.get(i);
            String size = stockSizes.get(i);
            int quantity = stockQtys.get(i);

            // Create a unique key for each product-size combination
            String key = productID + size;

            // Add the stock quantity to the availability HashMap
            stockAvailability.put(key, quantity);
        }

        return stockAvailability;
    }

    public static boolean checkStockAvailability(String productID, String size, int quantity) {
        int index = -1;

        // Find the index of the matching stock item
        for (int j = 0; j < stockProductIDs.size(); j++) {
            if (stockProductIDs.get(j).equals(productID) && stockSizes.get(j).equals(size)) {
                index = j;
                break;
            }
        }

        if (index != -1) {
            int currentQty = stockQtys.get(index);
            return currentQty >= quantity;
        } else {
            return false; // Stock item not found, or quantity not available
        }
    }

    public static void updatedTransactionFile(int check) throws IOException {
        String lastCtId = getLastCustomerId();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\Transaction.txt", true)) //write the prodID, size and quantity into transactionRecord file
                ) {
            for (int i = 0; i < prodIDList.size(); i++) {
                bw.append(lastCtId + "|");
                bw.append(prodIDList.get(i) + "|");
                bw.append(sizeList.get(i) + "|");
                bw.append(qtyList.get(i) + "\n");
            }
        }

        String memberID = null;
        String amount = null;
        String stringAmount = null;
        double MemberAmount = 0;
        if (check == 1) {
            LinkedHashMap<String, String[]> customerData = Customer.readFile();
            for (Map.Entry<String, String[]> entry : customerData.entrySet()) {
                if (entry.getKey().equals(lastCtId)) {
                    memberID = entry.getValue()[1];
                }
            }
            double discount = 0;
            int opt = 0;
            double TopUp = 0;
            LinkedHashMap<String, String[]> memberData = Member.readFile();
            for (Map.Entry<String, String[]> entry : memberData.entrySet()) {
                if (entry.getKey().equals(memberID)) {
                    amount = entry.getValue()[4];
                    MemberAmount = Double.parseDouble(amount);
                    if (subttlamt < 300) {
                        discount = 1;
                    } else if (subttlamt >= 300 && subttlamt < 500) {
                        discount = 0.95;
                    } else if (subttlamt >= 500 && subttlamt < 800) {
                        discount = 0.90;
                    } else if (subttlamt >= 800) {
                        discount = 0.85;
                    }
                    if ((subttlamt * discount) > MemberAmount) {
                        System.out.printf(ANSI_RED + "\nMember %s" + ANSI_RED + " Credit Amount not enough !!!\n", memberID + ANSI_BLACK);
                        System.out.printf(ANSI_BLACK + "Current Amount = RM %.2f\n", MemberAmount);
                        do {
                            System.out.println("""
                                               
                                           Please select an option below
                                           1. Top Up Credit Amount 
                                           2. Pay With Cash
                                           """);
                            System.out.print("Opt > ");
                            opt = input.nextInt();
                            input.nextLine();
                            int minAmount = (int) ((subttlamt - MemberAmount) + 50);
                            switch (opt) {
                                case 1 -> {
                                    do {
                                        System.out.printf("Top Up Amount (min RM %d, max 10000) > ", minAmount);
                                        try {
                                            TopUp = input.nextDouble();
                                            input.nextLine();
                                            if (TopUp < minAmount) {
                                                System.err.printf("Invalid input, Minimum Top Up Amount RM %d !!!\n", minAmount);
                                            } else if (TopUp > 10000) {
                                                System.out.println(ANSI_RED + "Invalid input, Maximum Top Up Amount RM 10000 !!!" + ANSI_BLACK);
                                            }
                                        } catch (Exception ex) {
                                            input.nextLine();
                                            System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                                        }
                                    } while (TopUp < minAmount || TopUp > 10000);
                                    MemberAmount += TopUp;
                                    System.out.println("Successful Top Up !!!\n");
                                }
                                case 2 -> {
                                    check = 0;
                                }
                            }
                        } while (opt != 1 && opt != 2);
                    }
                }
            }
            if (check == 1) {
                MemberAmount -= (subttlamt * discount * 1.06);
                stringAmount = Double.toString(MemberAmount);

                String[] newValue = memberData.get(memberID);
                newValue[4] = stringAmount;
                memberData.put(memberID, newValue);
                Member.TopUpMemberWriteFile(memberData);
            }
        }
        System.out.print("\nPress enter to generate receipt...");
        String enter = input.nextLine();
        clearJavaConsoleScreen();
        receipt(lastCtId, check);
    }

    private static String getLastCustomerId() {
        String lastLine = null;
        try (BufferedReader br = new BufferedReader(new FileReader("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\Customer.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            System.out.println("Unable to open customer file\n");
        }

        if (lastLine != null) {
            String[] fields = lastLine.split("\\|");
            if (fields.length > 0) {
                return fields[0].trim();
            }
        }
        return null;
    }

    public static void readStockFile() throws FileNotFoundException, IOException {
        BufferedReader br = new BufferedReader(new FileReader("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothesStock.txt"));
        while (br.ready()) {
            String line = br.readLine();
            String[] split = line.split("\\|");

            String stockProductID = split[0];
            String stockSize = split[1];
            int stockQty = Integer.parseInt(split[2]);

            // Add the split values to the ArrayLists
            stockProductIDs.add(stockProductID);
            stockSizes.add(stockSize);
            stockQtys.add(stockQty);
        }
    }

    public static void compareStock() {
        for (int i = 0; i < prodIDList.size(); i++) {
            String customerProductID = prodIDList.get(i);
            String customerSize = sizeList.get(i);
            int customerQty = qtyList.get(i);

            int index = -1;
            // Find the index of the matching stock item
            for (int j = 0; j < stockProductIDs.size(); j++) {
                if (stockProductIDs.get(j).equals(customerProductID) && stockSizes.get(j).equals(customerSize)) {
                    index = j;
                    break;
                }
            }

            if (index != -1) {
                int currentQty = stockQtys.get(index);
                if (currentQty >= customerQty) {
                    stockQtys.set(index, currentQty - customerQty);
                } else {
                    System.out.println("Not enough stock for " + customerProductID + ", " + customerSize);
                }
            }
        }
    }

    public static void updatedStockData(ArrayList<String> stockProductIDs, ArrayList<String> stockSizes, ArrayList<Integer> stockQty) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothesStock.txt"))) {
            for (int i = 0; i < stockProductIDs.size(); i++) {
                String productID = stockProductIDs.get(i);
                String size = stockSizes.get(i);
                int quantity = stockQty.get(i);
                writer.write(productID + "|" + size + "|" + quantity);
                writer.newLine(); // Add a newline character after each line
            }
        } catch (IOException ex) {
            // Print the exception details for debugging
            ex.printStackTrace();
        }
    }

    private static int availableQty(String inputProdID, String inputSize) {
        // Loop through your stock data to find the matching product and size
        for (int i = 0; i < stockProductIDs.size(); i++) {
            if (stockProductIDs.get(i).equals(inputProdID) && stockSizes.get(i).equalsIgnoreCase(inputSize)) {
                return stockQtys.get(i);
            }
        }
        return 0; // Return 0 if no matching product and size found
    }

    public static void printOrderDetails() throws IOException {
        recordSize = 0;
        double subttl = 0.00;
        if (!prodPrice.isEmpty()) {
            System.out.printf("\n%-3s %-20s %-4s %-5s\n", "Qty", "Product ID", "Size", "Price(RM)");
            System.out.printf("%-3s %-20s %-4s %-5s\n", "---", "-------------------", "----", "-----");

            for (int i = 0; i < prodIDList.size(); i++) {
                String prodID = prodIDList.get(i);
                String size = sizeList.get(i);
                int qty = qtyList.get(i);
                double qtyPrice = prodPrice.get(i) * qty;
                String formattedItem = String.format("%-3d %-20s %-4s %-5s\n", qty, prodID, size, qtyPrice);
                record.add(formattedItem);
                System.out.println(formattedItem);
                recordSize = i + 1;
                subttl += qtyPrice;
            }
            System.out.printf("%-3s %-20s %-4s %-5s\n", "---", "-------------------", "----", "-----");
            System.out.println("Subtotal: " + subttl + "\n");
            subttlamt = subttl;
        } else {
            System.out.println("\nYou are buying nothings!\n");
            login_Menu.orderMenu();
        }

    }

    public static void receipt(String id, int check) {
        double discount = 0;
        int discountLevel = 0;
        double afterDiscount = 0;
        String cashier = login_Menu.getCashier();
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        int hours = time.getHour();
        int minutes = time.getMinute();
        int seconds = time.getSecond();
        int ampm = time.get(ChronoField.AMPM_OF_DAY);
        String amPmString = (ampm == 0) ? "AM" : "PM";
        for (int i = 0; i < 60; i++) {
            System.out.print("-");
        }
        System.out.println("\n\t\t\tSummary");
        for (int i = 0; i < 60; i++) {
            System.out.print("-");
        }
        System.out.println("""
                           
                                              Boots.Do Outlet
                                          Boots and Dora GROUP BHD
                                    Jalan Tuanku Abdul Halim, Bukit DamanSara,
                                     50480 Kuala Lumpur, Wilayah Persekutuan 
                                               Kuala Lumpur
                                               +60123456789
                                            boots.do@gmail.com
                           ------------------------------------------------------------""");
        System.out.println(date + " " + hours + ":" + minutes + ":" + seconds + " " + amPmString);
        System.out.printf("Cashier : %s\n", cashier);
        System.out.printf("Customer ID : %s", id);
        System.out.println("""
                           
                           ------------------------------------------------------------
                             Qty   Product Description           Size      Price(RM)
                           ------------------------------------------------------------
                           """);
        for (int i = 0; i < prodIDList.size(); i++) {
            String prodID = prodIDList.get(i);
            char firstChar = prodID.charAt(0);
            if (firstChar == 'C') {
                Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt";
                LinkedHashMap<String, String[]> clothesMap = Product.readFile();
                for (Map.Entry<String, String[]> entry : clothesMap.entrySet()) {
                    if (entry.getKey().equals(prodID)) {
                        descList.add(entry.getValue()[1]);
                    }
                }
            } else if (firstChar == 'P') {
                Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt";
                LinkedHashMap<String, String[]> pantsMap = Product.readFile();
                for (Map.Entry<String, String[]> entry : pantsMap.entrySet()) {
                    if (entry.getKey().equals(prodID)) {
                        descList.add(entry.getValue()[1]);
                    }
                }
            } else {
                Product.filename = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt";
                LinkedHashMap<String, String[]> shoesMap = Product.readFile();
                for (Map.Entry<String, String[]> entry : shoesMap.entrySet()) {
                    if (entry.getKey().equals(prodID)) {
                        descList.add(entry.getValue()[1]);
                    }
                }
            }
            String desc = descList.get(i);
            String size = sizeList.get(i);
            int qty = qtyList.get(i);
            double qtyPrice = prodPrice.get(i) * qty;
            String formattedItem = String.format("   %-4d %-29s %-7s %7s\n", qty, desc, size, qtyPrice);
            System.out.println(formattedItem);
        }
        System.out.print("""
                           ------------------------------------------------------------
                           """);
        System.out.println("   " + prodIDList.size() + "    Item(s)");
        System.out.printf("        Subtotal                            %10.2f\n", subttlamt);
        if (check == 1) {
            if (subttlamt >= 300 && subttlamt < 500) {
                discount = 0.05;
                discountLevel = 5;
            } else if (subttlamt >= 500 && subttlamt < 800) {
                discount = 0.1;
                discountLevel = 10;
            } else if (subttlamt >= 800) {
                discount = 0.15;
                discountLevel = 15;
            } else {
                discount = 0;
                discountLevel = 0;
            }
            afterDiscount = subttlamt * discount;
            System.out.printf("        Member Discount(%d%s)                %10.2f(-)\n", discountLevel, "%", afterDiscount);
            subttlamt = subttlamt - afterDiscount;
        }
        System.out.printf("        Service Tax(6%s)                     %10.2f\n", "%", subttlamt * 0.06);
        System.out.print("""
                           ------------------------------------------------------------
                           """);
        System.out.printf("        Total                               %10.2f\n", subttlamt * 1.06);
        subttlamt = 0;
        System.out.println("\n\n\t    Thank you, have a nice dayyy !!!");
        System.out.print("\n\nPress enter return to main menu...");
        String enter = input.nextLine();
        clearJavaConsoleScreen();
    }
    //static void updatedTransactionFile() {
    //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    //}
}
