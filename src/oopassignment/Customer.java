/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

/**
 *
 * @author Tee Yi Hang
 */
import java.io.*;
import java.util.*;
import java.time.*;
public class Customer {
    private String id;
    private String meId = null;
    private LocalDate orderDate;
    private int customerId = 0;
    private static final String CUSTOMER_FILE = "Customer.txt";
   
    public Customer(){
        this.orderDate = LocalDate.now();
        String lastCustomerId = getLastCustomerId();
        if (lastCustomerId == null) {
            customerId = 0;
        } else {
            customerId = Integer.parseInt(lastCustomerId.substring(2));
        }
        this.id = "CT" + String.format("%03d", customerId + 1);
    }
    
    public Customer(String meId){
        this.meId = meId;
        this.orderDate = LocalDate.now();
        String lastCustomerId = getLastCustomerId();
        if (lastCustomerId == null) {
            customerId = 0;
        } else {
            customerId = Integer.parseInt(lastCustomerId.substring(2));
        }
        this.id = "CT" + String.format("%03d", customerId + 1);
    }
    
    public Customer(String id,String meId){
        this.id = id;
        this.meId = meId;
    }
    
    public String getId(){
        return id;
    }
    
    public void setId(String id){
        this.id = id;
    }
    
    public String getMemberId(){
        return meId;
    }
    
    public void setMemberId(String meId){
        this.meId = meId;
    }
    
     public LocalDate getOrderDate(){
        return orderDate;
    }
     
     public void setDate(LocalDate orderDate){
        this.orderDate= orderDate;
    }
    
    private static String getLastCustomerId() {
        String lastLine = null;
        try (BufferedReader br = new BufferedReader(new FileReader(CUSTOMER_FILE))) {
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
    
    public static void writeFile(Customer customer) {
        try (FileWriter fileWriter = new FileWriter(CUSTOMER_FILE, true)) {
            String formattedCustomer = customer.getId() + "|" + customer.getMemberId() + "|" + customer.getOrderDate() +"\n";
            fileWriter.write(formattedCustomer);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Unable open customer file !!!");
        }
    }
    
    public static LinkedHashMap<String, String[]> readFile() {
        LinkedHashMap<String, String[]> customerMap = new LinkedHashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(CUSTOMER_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2]};
                    customerMap.put(key, values);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Unable to open member file !!!");
            e.printStackTrace();
        }
        return customerMap;
    }
}
