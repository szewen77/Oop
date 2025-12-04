/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oopassignment;

/**
 *
 * @author
 *
 */
import java.io.*;
import java.util.*;

public class Staff extends Employee {

    private String upLineId;
    private static final String STAFF_FILE = "Staff.txt";

    public Staff(String name, String password, double salary, String upLineId) {
        super(name, password, false, salary);
        this.upLineId = upLineId;
    }
    
    public Staff(String id, String name, String password, String upLineId) {
        super(id, name, password);
        this.upLineId = upLineId;
    }

    public String getUpline(){
        return upLineId;
    }
    
    public void setUpLine(String upLineId){
        this.upLineId = upLineId;
    }
    
    @Override
    public String toString() {
        return String.format(
                "ID: " + super.getId() + "\n"
                + "Name: " + super.getName() + "\n"
                + "password: " + super.getPassword() + "\n"
                + "Salary: " + super.getSalary() + "\n");
    }
    
    public static void writeFile(Staff staff) {
        try (FileWriter fileWriter = new FileWriter(STAFF_FILE, true)) {
            String Salary = String.format("%.2f", staff.calculateSalary());
            String formattedStaff = staff.getId() + "|" + staff.getName() + "|" + staff.getPassword()
                    + "|" + staff.upLineId + "|" + Salary + "\n";
            fileWriter.write(formattedStaff);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Unable open staff file !!!");
        }
    }

   public static LinkedHashMap<String, String[]> readFile(){
        LinkedHashMap<String, String[]> managerMap = new LinkedHashMap<>();
        try {
            // Open the file for reading
            BufferedReader br = new BufferedReader(new FileReader(STAFF_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2],parts[3], parts[4]};
                    managerMap.put(key, values);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Unable to open staff file !!!");
            e.printStackTrace();
        }
        return managerMap;
    }
    
    protected static String getLastStaffId() {
        String lastLine = null;
        try (BufferedReader br = new BufferedReader(new FileReader(STAFF_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            System.out.println("Unable to open staff file\n");
        }

        if (lastLine != null) {
            String[] fields = lastLine.split("\\|");
            if (fields.length > 0) {
                return fields[0].trim();
            }
        }

        return null;
    }
    
     public static void deleteStaffWriteFile(LinkedHashMap<String, String[]> staffData){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(STAFF_FILE))) {
            for (Map.Entry<String, String[]> entry : staffData.entrySet()) {
                String staffID = entry.getKey();
                String[] staffInfo = entry.getValue();
                String line = staffID + "|" + staffInfo[1] + "|" + staffInfo[2] + "|" + staffInfo[3] + "|" + staffInfo[4];
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Unable to open staff file");
            e.printStackTrace();
        }
    }
     
     @Override
    public double calculateSalary(){
        double salaryAfterBonus = super.getSalary() * 1.1;
        return salaryAfterBonus;
    }
}
