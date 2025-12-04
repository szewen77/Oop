/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import static oopassignment.BootsDo.*;

/**
 *
 * @author TANJIANQUAN
 */
public class Product {

    static String filename;
    private static int choice;
    private int prodIDNum;
    private String productsID;
    private String dec;
    private double price;
    private String size;
    private String color;

    public Product(String productID, String dec, double price, String size, String color) {
        this.productsID = productID;
        this.dec = dec;
        this.price = price;
        this.size = size;
        this.color = color;

    }

    public Product(String dec, double price, String color) {
        this.dec = dec;
        this.price = price;
        this.color = color;
        String lastProdID = getLastProdId();
        if (lastProdID == null) {
            prodIDNum = 0;
        } else {
            String prod1 = lastProdID.substring(1);
            prodIDNum = Integer.parseInt(prod1);
        }

        if (choice == 1) {
            this.productsID = "C" + String.format("%03d", prodIDNum + 1);
        } else if (choice == 2) {
            this.productsID = "P" + String.format("%03d", prodIDNum + 1);
        } else if (choice == 3) {
            this.productsID = "S" + String.format("%03d", prodIDNum + 1);
        }
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getProductID() {
        return productsID;
    }

    public void setProductID(String productID) {
        this.productsID = productID;
    }

    public String getDec() {
        return dec;
    }

    public void setDec(String dec) {
        this.dec = dec;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    private static String getLastProdId() {
        String lastLine = null;

        String clothesFile = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt";
        String pantsFile = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt";
        String shoesFile = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt";
        if (choice == 1) {
            filename = clothesFile;
        } else if (choice == 2) {
            filename = pantsFile;
        } else {
            filename = shoesFile;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            System.out.println("Unable to open product file\n");
        }

        if (lastLine != null) {
            String[] fields = lastLine.split("\\|");
            if (fields.length > 0) {
                return fields[0].trim();
            }
        }
        return null;
    }

    public static void writeFile(Product product) {
        try (FileWriter fileWriter = new FileWriter(filename, true)) {
            String formattedProd = product.getProductID() + "|" + product.getDec() + "|" + product.getPrice()
                    + "|" + "S-XXL" + "|" + product.getColor() + "\n";
            fileWriter.write(formattedProd);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Unable open product file !!!");
        }
    }

    public static LinkedHashMap<String, String[]> readFile() {
        LinkedHashMap<String, String[]> prodMap = new LinkedHashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2], parts[3], parts[4]};
                    prodMap.put(key, values);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Unable to open product file !!!");
            e.printStackTrace();
        }
        return prodMap;
    }

    public static void addProduct() throws IOException {
        Scanner input = new Scanner(System.in);
        String newProdID;
        String newDec;
        double newPrice = 0;
        String newSize;
        int newQty = 0;
        String newColor;
        char yesno;
        char continueYesno;

        do {
            do {
                System.out.println("=============================================Add Product Categories================================================ ");
                System.out.println("1 = Clothes");
                System.out.println("2 = Pants");
                System.out.println("3 = Shoes");
                System.out.print("Enter choice :");

                try {
                    System.out.print("Enter choice: ");
                    choice = input.nextInt();
                    input.nextLine();

                    // Check if the choice is within the valid range (1-3)
                    if (choice < 1 || choice > 3) {
                        System.err.println("\nPlease enter valid integer (1,2,3)\n");
                    }
                } catch (Exception e) {
                    // Handle the exception (e.g., invalid input)
                    System.err.println("\nPlease enter valid integer (1,2,3)\n");
                    input.nextLine(); // Consume the invalid input
                    choice = 0; // Set choice to 0 to continue the loop
                }
            } while (choice < 1 || choice > 3);

            System.out.print("Enter Product Decription :");
            newDec = input.nextLine();

            do {
                System.out.print("Enter Price: ");
                try {
                    newPrice = input.nextDouble();
                    input.nextLine();
                    if (newPrice < 0) {
                        System.err.println("\nPrice cannot be negative. Please enter a ineteger price\n");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("\nInvalid input. Please enter a ineteger price\n");
                    input.nextLine(); // Consume the invalid input
                }
            } while (newPrice < 0);

            System.out.print("Enter Color :");
            newColor = input.nextLine();

            do {
                System.out.print("Enter Stock Quantity: ");
                try {
                    newQty = input.nextInt();
                    input.nextLine();
                    if (newQty < 0) {
                        System.out.println("\nStock quantity cannot be negative. Please enter a integer value.\n");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("\nInvalid input. Please enter a valid integer value.\n");
                    input.nextLine(); // Consume the invalid input

                }
            } while (newQty < 0);

            do {
                System.out.print("Confirm to add product? (Yes = Y || No = N :");
                yesno = input.next().charAt(0);
                yesno = Character.toUpperCase(yesno);
                if (yesno != 'Y' && yesno != 'N' && yesno != 'E') {
                    System.err.println("\nInvalid input!! Please enter Y / N  !!\n");
                } else if (yesno == 'Y') {
                    Product newProd = new Product(newDec, newPrice, newColor);
                    writeFile(newProd);
                    addStockProduct(newProd.getProductID(), newQty);
                } else if (yesno == 'N') {
                    System.out.println("Cancel add items successful!");
                }
            } while (yesno != 'Y' && yesno != 'N');

            do {
                System.out.print("Do you want to continue add product (Yes = Y || No = N) :");
                continueYesno = input.next().charAt(0);
                input.nextLine();
                continueYesno = Character.toUpperCase(continueYesno);
                if (continueYesno != 'Y' && continueYesno != 'N') {
                    System.err.println("Please enter Y or N!!!");
                }
            } while (continueYesno != 'Y' && continueYesno != 'N');
        } while (continueYesno == 'Y');
    }

    public static void deleteProduct() throws IOException {
        Scanner input = new Scanner(System.in);
        String clothesFile = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothes.txt";
        String pantsFile = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\pants.txt";
        String shoesFile = "D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\shoes.txt";

        System.out.println("Categories ");
        System.out.println("1 = Clothes");
        System.out.println("2 = Pants");
        System.out.println("3 = Shoes");

        do {
            System.out.print("Enter choice :");
            try {
                choice = input.nextInt();
                input.nextLine();

                // Check if the choice is within the valid range (1-3)
                if (choice < 1 || choice > 3) {
                    System.err.println("\nPlease enter valid integer (1,2,3)\n");
                }
            } catch (Exception e) {
                // Handle the exception (e.g., invalid input)
                System.err.println("\nPlease enter valid integer (1,2,3)\n");
                input.nextLine(); // Consume the invalid input
                choice = 0; // Set choice to 0 to continue the loop
            }
        } while (choice < 1 || choice > 3);

        if (choice == 1) {
            filename = clothesFile;
        } else if (choice == 2) {
            filename = pantsFile;
        } else {
            filename = shoesFile;
        }

        LinkedHashMap<String, String[]> productMap = readFile();
        char continueDelete;
        char sure;
        boolean check;
        String productID;
        String[] productInfo;
        String green = "\u001B[32m"; // Green
        String reset = "\u001B[0m"; // Reset color to default

        do {
            do {
                System.out.print("Enter product id : ");
                productID = input.nextLine();
                productInfo = productMap.get(productID);
                if (productInfo == null) {
                    System.err.println("\nproduct id no exists\n");
                    check = false;
                } else {
                    check = true;
                }
            } while (!check);

            System.out.printf("product id : |%-10s| |%-20s| |%-10s| |-%10s| |%-10s|", productInfo[0], productInfo[1], productInfo[2], productInfo[3], productInfo[4]);

            do {
                System.out.printf("\nSure to delete this product ?  (y = yes / n = no ) > ");
                sure = input.next().charAt(0);
                input.nextLine();
                sure = Character.toLowerCase(sure);
                if (sure == 'y') {
                    productMap.remove(productID);
                    deleteProductWriteFile(productMap);
                    Stock.deleteStock(productID);
                    System.out.println(green + "Successful delete !!!\n " + reset);
                } else if (sure == 'n') {
                    System.out.println("Fail to delete !!!\n");
                } else {
                    System.err.println("Please enter Y / N");
                }
            } while (sure != 'y' && sure != 'n');

            do {
                System.out.printf("Continue to delete ? > (y = yes / n = no ) > ");
                continueDelete = input.next().charAt(0);
                input.nextLine();
                continueDelete = Character.toLowerCase(continueDelete);
                if (continueDelete == 'y' || continueDelete == 'n') {
                    break;
                } else {
                    System.err.println("\nPlease enter Y / N\n");
                }
            } while (continueDelete != 'y' && continueDelete != 'n');

        } while (continueDelete == 'y');
    }

    public static void deleteProductWriteFile(LinkedHashMap<String, String[]> productMap) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Map.Entry<String, String[]> entry : productMap.entrySet()) {
                String productID = entry.getKey();
                String[] productInfo = entry.getValue();
                String line = productID + "|" + productInfo[1] + "|" + productInfo[2]
                        + "|" + "S-XXL" + "|" + productInfo[4];
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Unable to open product file");
            e.printStackTrace();
        }
    }

    public static void addStockProduct(String newProd, int qty) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\tarc sem 4\\AACS 2204 OOPT\\code\\assignment\\clothesStock.txt", true))) {
            String[] sizeArray = {"S", "M", "L", "XL", "XXL"};
            for (int i = 0; i < sizeArray.length; i++) {
                String productID = newProd;
                String size = sizeArray[i];
                int quantity = qty;
                writer.write(productID + "|" + size + "|" + quantity);
                writer.newLine(); // Add a newline character after each line
            }
        } catch (IOException ex) {
            // Print the exception details for debugging
            ex.printStackTrace();
        }
    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return String.format("| Product ID :%-5s | Description :%-25s | Price :%-7.2f | Size :%-5s | Colour :%-10s", productsID, dec, price, size, color);
    }

}
