/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

import java.io.File;
import java.util.ArrayList;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 *
 * @author TANJIANQUAN
 */
public class ReadFile {
    
    public static ArrayList<Product> readProduct(String fileName, String category) throws IOException {
        ArrayList<Product> products = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("File not found :" + fileName);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            while (br.ready()) {
                String line = br.readLine();
                String[] split = line.split("\\|");

                String productID = split[0];
                String dec = split[1];
                double price = Double.parseDouble(split[2]);

                try {
                    Product product;

                    if (category.equalsIgnoreCase("Clothes") && split.length == 5) {
                        String size = split[3];
                        String color = split[4];
                        product = new Product(productID, dec, price, size, color);
                    } else if (category.equalsIgnoreCase("Pants") && split.length == 5) {
                        String size = split[3];
                        String color = split[4];
                        product = new Product(productID, dec, price, size, color);
                    } else if (category.equalsIgnoreCase("Shoes") && split.length == 5) {
                        String size = split[3];
                        String color = split[4];
                        product = new Product(productID, dec, price, size, color);
                    } else {
                        continue;
                    }
                    products.add(product);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return products;
    }
}
