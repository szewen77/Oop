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
import static oopassignment.BootsDo.*;
import java.text.*;

public class Manager extends Employee {

    private static final String MANAGER_FILE = "Manager.txt";
    static int count = 0;

    public Manager(String name, String password, double salary) {
        super(name, password, true, salary);
    }

    public Manager(String id, String name, String password) {
        super(id, name, password);
    }

    @Override
    public String toString() {
        return String.format(
                "ID: " + super.getId() + "\n"
                + "Name: " + super.getName() + "\n"
                + "password: " + super.getPassword() + "\n"
                + "Salary: " + super.getSalary() + "\n");
    }

    public static void writeFile(Manager manager) {
        try (FileWriter fileWriter = new FileWriter(MANAGER_FILE, true)) {
            String Salary = String.format("%.2f", manager.calculateSalary());
            String formattedManager = manager.getId() + "|" + manager.getName() + "|" + manager.getPassword() + "|" + Salary + "\n";
            fileWriter.write(formattedManager);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Unable open manager file !!!");
        }
    }

    public static LinkedHashMap<String, String[]> readFile() {
        LinkedHashMap<String, String[]> managerMap = new LinkedHashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(MANAGER_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2], parts[3]};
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

    protected static String getLastManagerId() {
        String lastLine = null;
        try (BufferedReader br = new BufferedReader(new FileReader(MANAGER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            System.out.println("Unable to open manager file\n");
        }

        if (lastLine != null) {
            String[] fields = lastLine.split("\\|");
            if (fields.length > 0) {
                return fields[0].trim();
            }
        }

        return null;
    }

    public static void EmployeeMenu() {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        int opt = 0;
        do {
            System.out.println("""
                               
                           EMPLOYEE MENU
                           1. Display
                           2. Register
                           3. Search
                           4. Modify
                           5. Delete
                           6. Return to Main Menu
                           """);
            System.out.print("Option > ");
            try {
                opt = input.nextInt();
                switch (opt) {
                    case 1 ->
                        //display
                        display();
                    case 2 -> {
                        //register
                        int add = 0;
                        do {
                            System.out.println("""
                                           
                                           REGISTER FUNCTION
                                           1. Add Manager 
                                           2. Add Staff
                                           3. Return to Employee Menu
                                           """);
                            System.out.print("Add > ");
                            try {
                                add = input.nextInt();
                                input.nextLine();

                                if (add < 1 || add > 3) {
                                    System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                                }
                            } catch (Exception ex) {
                                input.nextLine();
                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                            }
                            register(add);
                        } while (add != 3);
                    }
                    case 3 -> {
                        //search
                        int search = 0;
                        do {
                            System.out.println("""
                                           
                                           SEARCH FUNCTION
                                           1. Search Manager 
                                           2. Search Staff
                                           3. Return to Employee Menu
                                           """);
                            System.out.print("Search > ");
                            try {
                                search = input.nextInt();
                                input.nextLine();

                                if (search < 1 || search > 3) {
                                    System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                                }
                            } catch (Exception ex) {
                                input.nextLine();
                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                            }
                            search(search);
                        } while (search != 3);
                    }
                    case 4 -> {
                        //modify
                        int modify = 0;
                        do {
                            System.out.println("""
                                           
                                           MODIFY FUNCTION
                                           1. Modify Manager Info
                                           2. Modify Staff Info
                                           3. Return to Employee Menu
                                           """);
                            System.out.print("Modify > ");
                            try {
                                modify = input.nextInt();
                                input.nextLine();

                                if (modify < 1 || modify > 3) {
                                    System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                                }
                            } catch (Exception ex) {
                                input.nextLine();
                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                            }
                            modify(modify);
                        } while (modify != 3);
                    }
                    case 5 -> {
                        //delete
                        int delete = 0;
                        do {
                            System.out.println("""
                                           
                                           DELETE FUNCTION
                                           1. Delete Manager 
                                           2. Delete Staff
                                           3. Return to Employee Menu
                                           """);
                            System.out.print("Delete > ");
                            try {
                                delete = input.nextInt();
                                input.nextLine();

                                if (delete < 1 || delete > 3) {
                                    System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                                }
                            } catch (Exception ex) {
                                input.nextLine();
                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                            }
                            delete(delete);
                        } while (delete != 3);
                    }
                    case 6 -> {
                        //return
                        break;
                    }
                    default ->
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 to 6 !!!" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (opt != 6);
    }

    public static void display() {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        System.out.println("\nManager Info");
        for (int i = 0; i < 100; i++) {
            System.out.print("-");
        }
        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\n", "Id", "Name", "Password", "Salary");
        managerData.forEach((key, value) -> {
            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3]);
        });
        System.out.println("\nStaff Info");
        for (int i = 0; i < 100; i++) {
            System.out.print("-");
        }
        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\t\t%s\n", "Id", "Name", "Password", "Upline", "Salary");
        staffData.forEach((key, value) -> {
            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
        });
    }

    public static void register(int add) {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        char continueAdd;
        double salary = 0;
        switch (add) {
            case 1 -> {
                do {
                    System.out.print("Enter manager's name : ");
                    String Mname = input.nextLine();
                    System.out.print("Enter manager's password : ");
                    String pass = input.nextLine();

                    do {
                        System.out.print("Enter manager's salary : ");
                        try {
                            salary = input.nextDouble();
                            if (salary < 2000) {
                                System.out.println("Salary must more than 2000");
                            } else if (salary > 6000) {
                                System.out.println("Maximum salary is 6000");
                            }
                        } catch (Exception ex) {
                            input.nextLine();
                            System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
                        }
                    } while (salary < 2000 || salary > 6000);

                    Manager newManager = new Manager(Mname, pass, salary);
                    System.out.println("");
                    System.out.println(newManager.toString());

                    char sure;
                    do {
                        System.out.printf("Sure to add this manager ?  (y = yes / n = no ) > ");
                        sure = Character.toUpperCase(input.next().charAt(0));
                        if (sure != 'Y' && sure != 'N') {
                            System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                        }
                    } while (sure != 'Y' && sure != 'N');

                    if (sure == 'Y') {
                        Manager.writeFile(newManager);
                        System.out.println("Successful added !!!\n");
                    } else {
                        System.out.println("Fail to add !!!\n");
                    }

                    do {
                        System.out.printf("Continue to add ? > (y = yes / n = no ) > ");
                        continueAdd = Character.toUpperCase(input.next().charAt(0));
                        if (continueAdd != 'Y' && continueAdd != 'N') {
                            System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                        }
                    } while (continueAdd != 'Y' && continueAdd != 'N');

                    if (continueAdd == 'N') {
                        break;
                    }
                } while (continueAdd == 'Y');
            }

            case 2 -> {
                boolean isValid = false;
                String upline;
                do {
                    System.out.print("Enter staff's name : ");
                    String Sname = input.nextLine();
                    System.out.print("Enter staff's password : ");
                    String pass = input.nextLine();

                    do {
                        System.out.print("Enter staff's upline id : ");
                        upline = input.nextLine();

                        for (Map.Entry<String, String[]> entry : managerData.entrySet()) {
                            String key = entry.getKey();
                            if (key.equals(upline)) {
                                isValid = true;
                            }
                        }
                        if(isValid == false){
                            System.err.println("Manager id doesn't exists");
                        }
                    } while (isValid == false);

                    do {
                        System.out.print("Enter staff's salary : ");
                        try {
                            salary = input.nextDouble();
                            if (salary < 1500) {
                                System.out.println("Salary must more than 1500");
                            } else if (salary > 3000) {
                                System.out.println("Maximum salary is 3000");
                            }
                        } catch (Exception ex) {
                            input.nextLine();
                            System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
                        }
                    } while (salary < 1500 || salary > 3000);

                    Staff newStaff = new Staff(Sname, pass, salary, upline);

                    System.out.println("");
                    System.out.println(newStaff.toString());

                    System.out.printf("Sure to add this staff ?  (y = yes / n = no ) > ");
                    char sure = input.next().charAt(0);
                    input.nextLine();
                    sure = Character.toLowerCase(sure);

                    if (sure == 'y') {
                        Staff.writeFile(newStaff);
                        System.out.println("Successful added !!!\n");
                    } else if (sure == 'n') {
                        System.out.println("Fail to add !!!\n");
                    }
                    System.out.printf("Continue to add ? > (y = yes / n = no ) > ");
                    continueAdd = input.next().charAt(0);
                    input.nextLine();
                    continueAdd = Character.toLowerCase(continueAdd);
                    if (continueAdd == 'n') {
                        break;
                    }
                } while (continueAdd == 'y');
            }

            case 3 -> {
                break;
            }
        }
    }

    public static void search(int search) {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        switch (search) {
            case 1 -> {
                count = 0;
                System.out.print("Enter manager's id : ");
                String id = input.nextLine();
                System.out.printf("\n\nManager Info about the ID %s\n", id);
                for (int i = 0; i < 100; i++) {
                    System.out.print("-");
                }
                System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\n", "Id", "Name", "Password", "Salary");

                managerData.forEach((key, value) -> {
                    if (key.equals(id)) {
                        System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3]);
                        count++;
                    }
                });

                if (count == 0) {
                    System.out.printf("\nMember ID %s not found\n", id);
                } else {
                    System.out.println("");
                }
            }
            case 2 -> {
                int field = 0;
                do {
                    System.out.print("""
                                     
                                     Select a field to search
                                     1. Staff Id
                                     2. Upline
                                     3. Return to Seach Function
                                     """);
                    System.out.print("\nField > ");
                    try {
                        field = input.nextInt();
                        input.nextLine();

                        if (field < 1 || field > 3) {
                            System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                        } else {
                            switch (field) {
                                case 1 -> {
                                    count = 0;
                                    System.out.print("Enter staff's id : ");
                                    String id = input.nextLine();

                                    System.out.printf("\n\nStaff Info about the ID %s\n", id);
                                    for (int i = 0; i < 100; i++) {
                                        System.out.print("-");
                                    }

                                    System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\t\t%s\n", "Id", "Name", "Password", "Upline", "Salary");

                                    staffData.forEach((key, value) -> {
                                        if (key.equals(id)) {
                                            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
                                            count++;
                                        }
                                    });

                                    if (count == 0) {
                                        System.out.printf("\nStaff ID %s not found\n", id);
                                    } else {
                                        System.out.println("");
                                    }
                                }
                                case 2 -> {
                                    count = 0;
                                    System.out.print("Enter upline id : ");
                                    String upline = input.nextLine();

                                    System.out.printf("\n\nStaff Info about the upline ID %s\n", upline);
                                    for (int i = 0; i < 100; i++) {
                                        System.out.print("-");
                                    }

                                    System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\t\t%s\n", "Id", "Name", "Password", "Upline", "Salary");

                                    staffData.forEach((key, value) -> {
                                        if (value[3].equals(upline)) {
                                            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
                                            count++;
                                        }
                                    });

                                    if (count == 0) {
                                        System.out.printf("\nStaff with upline ID %s not found\n", upline);
                                    } else {
                                        System.out.println("");
                                    }
                                }
                                case 3 -> {
                                    break;
                                }
                            }
                        }
                    } catch (Exception ex) {
                        input.nextLine();
                        System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                    }
                } while (field != 3);
            }
            case 3 -> {
                break;
            }
        }
    }

    public static void modify(int modify) {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        char continueModify;
        switch (modify) {
            case 1 -> {
                System.out.print("Enter manager's id : ");
                String id = input.nextLine();
                if (managerData.containsKey(id)) {
                    System.out.printf("\nManager Info about the ID %s\n", id);
                    for (int i = 0; i < 100; i++) {
                        System.out.print("-");
                    }
                    System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\n", "Id", "Name", "Password", "Salary");

                    managerData.forEach((key, value) -> {
                        if (key.equals(id)) {
                            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\n");
                        }
                    });

                    int opt = 0;
                    do {
                        System.out.printf("""
                                           
                                           Select field to modify manager %s info
                                           1. Name
                                           2. Password
                                           3. Salary
                                           4. Return to Modify Function
                                           """, id);
                        System.out.print("Opt > ");
                        try {
                            opt = input.nextInt();
                            input.nextLine();

                            if (opt < 1 || opt > 4) {
                                System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                            } else {
                                char sure;
                                switch (opt) {
                                    case 1 -> {
                                        System.out.print("\nEnter the new name : ");
                                        String newName = input.nextLine();

                                        do {
                                            System.out.printf("Sure to modify this manager name ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = managerData.get(id);
                                            newValue[1] = newName;
                                            managerData.put(id, newValue);
                                            deleteManagerWriteFile(managerData);
                                            System.out.println("Successful modify !!!");
                                        } else if (sure == 'N') {
                                            System.out.println("Fail to modify !!!");
                                        }
                                    }
                                    case 2 -> {

                                        System.out.print("Enter the new password : ");
                                        String newPassword = input.nextLine();

                                        do {
                                            System.out.printf("Sure to modify this manager password ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = managerData.get(id);
                                            newValue[2] = newPassword;
                                            managerData.put(id, newValue);
                                            deleteManagerWriteFile(managerData);
                                            System.out.println("Successful modify !!!\n");
                                        } else if (sure == 'n') {
                                            System.out.println("Fail to modify !!!\n");
                                        }
                                    }
                                    case 3 -> {
                                        double newSalary = 0;
                                        do {
                                            System.out.print("Enter manager's salary : ");
                                            try {
                                                newSalary = input.nextDouble();
                                                if (newSalary < 2000) {
                                                    System.out.println("Salary must more than 2000");
                                                } else if (newSalary > 6000) {
                                                    System.out.println("Maximum salary is 6000");
                                                }
                                            } catch (Exception ex) {
                                                input.nextLine();
                                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
                                            }
                                        } while (newSalary < 2000 || newSalary > 6000);

                                        do {
                                            System.out.printf("Sure to modify this manager salary ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = managerData.get(id);
                                            newSalary *= 1.2;
                                            newValue[3] = String.format("%.2f", newSalary);
                                            managerData.put(id, newValue);
                                            deleteManagerWriteFile(managerData);
                                            System.out.println("Successful modify !!!\n");
                                        } else if (sure == 'n') {
                                            System.out.println("Fail to modify !!!\n");
                                        }
                                    }
                                    case 4 -> {
                                        break;
                                    }
                                }
                            }
                        } catch (Exception ex) {
                            input.nextLine();
                            System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                        }
                    } while (opt != 4);
                } else {
                    System.out.printf("Manager Id %s not found\n", id);
                }
            }
            case 2 -> {
                System.out.print("Enter staff's id : ");
                String id = input.nextLine();
                if (staffData.containsKey(id)) {
                    System.out.printf("\n\nStaff Info about the ID %s\n", id);
                    for (int i = 0; i < 100; i++) {
                        System.out.print("-");
                    }

                    System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\t\t%s\n", "Id", "Name", "Password", "Upline", "Salary");

                    staffData.forEach((key, value) -> {
                        if (key.equals(id)) {
                            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4] + "\n");
                        }
                    });

                    int opt = 0;
                    do {
                        System.out.println("""
                                           
                                           Select field to modify staff info
                                           1. Name
                                           2. Password
                                           3. Upline
                                           4. Salary
                                           5. Return to Modify Function
                                           """);
                        System.out.print("Opt > ");
                        try {
                            opt = input.nextInt();
                            input.nextLine();

                            if (opt < 1 || opt > 5) {
                                System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 3" + ANSI_BLACK);
                            } else {
                                char sure;
                                switch (opt) {
                                    case 1 -> {
                                        System.out.print("Enter the new name : ");
                                        String newName = input.nextLine();

                                        do {
                                            System.out.printf("Sure to modify this staff name ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = staffData.get(id);
                                            newValue[1] = newName;
                                            staffData.put(id, newValue);
                                            Staff.deleteStaffWriteFile(staffData);
                                            System.out.println("Successful modify !!!\n");
                                        } else if (sure == 'n') {
                                            System.out.println("Fail to modify !!!\n");
                                        }
                                    }
                                    case 2 -> {

                                        System.out.print("Enter the new password : ");
                                        String newPassword = input.nextLine();

                                        do {
                                            System.out.printf("Sure to modify this staff password ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = staffData.get(id);
                                            newValue[2] = newPassword;
                                            staffData.put(id, newValue);
                                            Staff.deleteStaffWriteFile(staffData);
                                            System.out.println("Successful modify !!!\n");
                                        } else if (sure == 'N') {
                                            System.out.println("Fail to modify !!!\n");
                                        }
                                    }
                                    case 3 -> {
                                        boolean isValid = false;
                                        String newUpline;
                                        do {
                                            System.out.print("Enter the new upline : ");
                                            newUpline = input.nextLine();

                                            if (managerData.containsKey(newUpline)) {
                                                isValid = true;
                                            } else {
                                                System.out.printf("Upline ID %s does not exist, please enter again\n", newUpline);
                                            }
                                        } while (isValid == false);

                                        do {
                                            System.out.printf("Sure to modify this staff upline ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = staffData.get(id);
                                            newValue[3] = newUpline;
                                            staffData.put(id, newValue);
                                            Staff.deleteStaffWriteFile(staffData);
                                            System.out.println("Successful modify !!!\n");
                                        } else if (sure == 'N') {
                                            System.out.println("Fail to modify !!!\n");
                                        }
                                    }
                                    case 4 -> {
                                        double newSalary = 0;
                                        do {
                                            System.out.print("Enter staff's salary : ");
                                            try {
                                                newSalary = input.nextDouble();
                                                if (newSalary < 1500) {
                                                    System.out.println("Salary must more than 1500");
                                                } else if (newSalary > 3000) {
                                                    System.out.println("Maximum salary is 3000");
                                                }
                                            } catch (Exception ex) {
                                                input.nextLine();
                                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer" + ANSI_BLACK);
                                            }
                                        } while (newSalary < 1500 || newSalary > 3000);

                                        do {
                                            System.out.printf("Sure to modify this staff salary ?  (y = yes / n = no ) > ");
                                            sure = Character.toUpperCase(input.next().charAt(0));

                                            if (sure != 'Y' && sure != 'N') {
                                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                                            }
                                        } while (sure != 'Y' && sure != 'N');

                                        if (sure == 'Y') {
                                            String[] newValue = staffData.get(id);
                                            newSalary *= 1.1;
                                            newValue[4] = String.format("%.2f", newSalary);
                                            staffData.put(id, newValue);
                                            Staff.deleteStaffWriteFile(staffData);
                                            System.out.println("Successful modify !!!\n");
                                        } else if (sure == 'n') {
                                            System.out.println("Fail to modify !!!\n");
                                        }
                                    }
                                    case 5 -> {
                                        break;
                                    }
                                }
                            }
                        } catch (Exception ex) {
                            input.nextLine();
                            System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                        }
                    } while (opt != 5);
                } else {
                    System.out.printf("Staff Id %s not found\n", id);
                }
            }
            case 3 -> {
                break;
            }
        }
    }

    public static void delete(int delete) {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        char continueDelete;
        char sure;
        switch (delete) {
            case 1 -> {
                do {
                    System.out.print("Enter manager's id : ");
                    String Mid = input.nextLine();

                    if (managerData.containsKey(Mid)) {
                        System.out.printf("\n\nManager Info about the ID %s\n", Mid);
                        for (int i = 0; i < 100; i++) {
                            System.out.print("-");
                        }

                        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\n", "Id", "Name", "Password", "Salary");

                        managerData.forEach((key, value) -> {
                            if (key.equals(Mid)) {
                                System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\n");
                            }
                        });

                        do {
                            System.out.printf("Sure to delete this manager ?  (y = yes / n = no ) > ");
                            sure = Character.toUpperCase(input.next().charAt(0));
                            input.nextLine();

                            if (sure != 'Y' && sure != 'N') {
                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                            }
                        } while (sure != 'Y' && sure != 'N');

                        if (sure == 'Y') {
                            checkupline(Mid);
                            managerData.remove(Mid);
                            deleteManagerWriteFile(managerData);
                            System.out.println("Successful delete !!!\n");
                        } else {
                            System.out.println("Fail to delete !!!\n");
                        }
                    } else {
                        System.out.printf("Manager Id %s not found\n", Mid);
                    }

                    do {
                        System.out.printf("Continue to delete ? > (y = yes / n = no ) > ");
                        continueDelete = Character.toUpperCase(input.next().charAt(0));
                        input.nextLine();

                        if (continueDelete != 'Y' && continueDelete != 'N') {
                            System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                        }
                    } while (continueDelete != 'Y' && continueDelete != 'N');

                    if (continueDelete == 'N') {
                        break;
                    }
                } while (continueDelete == 'Y');
            }
            case 2 -> {
                do {
                    System.out.print("Enter staff's id : ");
                    String Sid = input.nextLine();

                    if (staffData.containsKey(Sid)) {
                        System.out.printf("\n\nStaff Info about the ID %s\n", Sid);
                        for (int i = 0; i < 100; i++) {
                            System.out.print("-");
                        }

                        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\t\t%s\n", "Id", "Name", "Password", "Upline", "Salary");

                        staffData.forEach((key, value) -> {
                            if (key.equals(Sid)) {
                                System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4] + "\n");
                            }
                        });

                        do {
                            System.out.printf("Sure to delete this staff ?  (y = yes / n = no ) > ");
                            sure = Character.toUpperCase(input.next().charAt(0));

                            if (sure != 'Y' && sure != 'N') {
                                System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                            }
                        } while (sure != 'Y' && sure != 'N');

                        if (sure == 'Y') {
                            staffData.remove(Sid);
                            Staff.deleteStaffWriteFile(staffData);
                            System.out.println("Successful delete !!!\n");
                        } else {
                            System.out.println("Fail to delete !!!\n");
                        }
                    } else {
                        System.out.printf("Staff Id %s not found\n", Sid);
                    }

                    do {
                        System.out.printf("Continue to delete ? > (y = yes / n = no ) > ");
                        continueDelete = Character.toUpperCase(input.next().charAt(0));

                        if (continueDelete != 'Y' && continueDelete != 'N') {
                            System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                        }
                    } while (continueDelete != 'Y' && continueDelete != 'N');

                    if (continueDelete == 'N') {
                        break;
                    }
                } while (continueDelete == 'Y');
            }

            case 3 -> {
                break;
            }
        }
    }

    public static void checkupline(String Mid) {
        LinkedHashMap<String, String[]> managerData = Manager.readFile();
        LinkedHashMap<String, String[]> staffData = Staff.readFile();
        System.out.printf("\nStaff with Upline Id %s\n", Mid);
        for (int i = 0; i < 100; i++) {
            System.out.print("-");
        }
        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t%s\t\t%s\n", "Id", "Name", "Password", "Upline", "Salary");

        staffData.forEach((key, value) -> {
            if (value[3].equals(Mid)) {
                System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
            }
        });

        boolean isValid = false;
        String newUp;
        do {
            System.out.printf("\nPlease enter the new upline id for these staff (%s) > ", Mid);
            newUp = input.nextLine();

            if (managerData.containsKey(newUp)) {
                isValid = true;
                for (Map.Entry<String, String[]> entry : staffData.entrySet()) {
                    String[] values = entry.getValue();
                    for (String value : values) {
                        if (value.contains(Mid)) {
                            values[3] = newUp;
                        }
                    }
                }
                Staff.deleteStaffWriteFile(staffData);
            } else {
                System.out.printf("Upline ID %s does not exist, please enter again\n", newUp);
            }
        } while (isValid == false);

    }

    public static void deleteManagerWriteFile(LinkedHashMap<String, String[]> managerData) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MANAGER_FILE))) {
            for (Map.Entry<String, String[]> entry : managerData.entrySet()) {
                String managerID = entry.getKey();
                String[] managerInfo = entry.getValue();
                String line = managerID + "|" + managerInfo[1] + "|" + managerInfo[2] + "|" + managerInfo[3];
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Unable to open manager file");
            e.printStackTrace();
        }
    }

    @Override
    public double calculateSalary() {
        double salaryAfterBonus = super.getSalary() * 1.2;
        return salaryAfterBonus;
    }
}
