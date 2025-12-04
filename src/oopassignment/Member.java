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
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import static oopassignment.BootsDo.*;

public class Member {

    private String meId;
    private String icNo;
    private String name;
    private LocalDate joinDate;
    private double creditAmount;
    private int memberId = 0;
    private static final String MEMBER_FILE = "Member.txt";

    public Member(String icNo, String name, double creditAmount) {
        this.icNo = icNo;
        this.name = name;
        this.joinDate = LocalDate.now();
        this.creditAmount = creditAmount;
        String lastMemberId = getLastMemberId();
        if (lastMemberId == null) {
            memberId = 0;
        } else {
            memberId = Integer.parseInt(lastMemberId.substring(2));
        }
        this.meId = "ME" + String.format("%03d", memberId + 1);
    }

    public String getId() {
        return meId;
    }

    public String getName() {
        return name;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public String getIc() {
        return icNo;
    }

    public double getCredit() {
        return creditAmount;
    }

    public void setId(String meId) {
        this.meId = meId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public void setIc(String icNo) {
        this.icNo = icNo;
    }

    public void setCredit(double creditAmount) {
        this.creditAmount = creditAmount;
    }

    private static String getLastMemberId() {
        String lastLine = null;
        try (BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            System.out.println("Unable to open member file\n");
        }

        if (lastLine != null) {
            String[] fields = lastLine.split("\\|");
            if (fields.length > 0) {
                return fields[0].trim();
            }
        }
        return null;
    }

    public static void register(String ic) throws IOException {
        String icNo;
        String name;
        char confirm;
        int credit = 0;
        boolean isValid;
        boolean isDuplicate;
        /*do {
            System.out.print("\nEnter IC No : ");
            icNo = input.nextLine();
            isValid = validateIC(icNo);
        } while (!isValid);*/

        System.out.print("Enter name : ");
        name = input.nextLine();

        do {
            System.out.print("Enter credit amount ( minimum RM 50 ) : ");
            credit = input.nextInt();
            if (credit < 50) {
                System.out.println("Minimum RM 50 !!! ");
            }
        } while (credit < 50);

        do {
            System.out.print("Sure to become member ? ( y = yes / n = no ) : ");
            confirm = input.next().charAt(0);
            input.nextLine();

            if (confirm == 'y' || confirm == 'Y') {
                Member newMem = new Member(ic, name, credit);
                writeFile(newMem);
                String memberId = getMemberId(ic);
                Customer newCust = new Customer(memberId);
                Customer.writeFile(newCust);

            } else if (confirm == 'n' || confirm == 'N') {
                Purchase.confirmMember();
            } else {
                System.out.println("Invalid please enter again...");
            }

        } while (confirm != 'y' && confirm != 'Y' && confirm != 'n' && confirm != 'N');
    }

    public static boolean validateIC(String ic) {
        if (ic.length() != 12) {
            return false;
        }

        String birthDatePart = ic.substring(0, 6);
        String placeOfBirthPart = ic.substring(6, 8);

        if (!isValidDate(birthDatePart)) {
            return false;
        }

        if (!isValidPb(placeOfBirthPart)) {
            return false;
        }

        return true;
    }

    public static boolean isValidDate(String birthDatePart) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyMMdd");

        try {
            LocalDate parsedDate = LocalDate.parse(birthDatePart, dateFormat);
            LocalDate currentDate = LocalDate.now();
            LocalDate earliestDate = LocalDate.of(1900, 1, 1);

            int year = parsedDate.getYear();
            int century = currentDate.getYear() - 2000;

            if (year >= 0 && year <= century) {
                year += 2000;
            } else {
                year += 1900;
            }

            LocalDate parsedWithCentury = LocalDate.of(year, parsedDate.getMonth(), parsedDate.getDayOfMonth());

            if (parsedDate.isAfter(parsedWithCentury) || parsedDate.isBefore(earliestDate)) {
                System.out.println("date in ic is doesn't exists...");
                return false;
            }
            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isValidPb(String placeOfBirth) {
        int pb = Integer.parseInt(placeOfBirth);

        if (pb > 59 || pb < 0) {
            System.out.println("place of birth in ic doesn't futfill format...");
            return false;
        }

        return true;
    }

    public static void writeFile(Member member) {
        try (FileWriter fileWriter = new FileWriter(MEMBER_FILE, true)) {
            String formattedMember = member.getId() + "|" + member.getIc() + "|" + member.getName()
                    + "|" + member.getJoinDate() + "|" + member.getCredit() + "\n";
            fileWriter.write(formattedMember);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Unable open member file !!!");
        }
    }

    public static LinkedHashMap<String, String[]> readFile() {
        LinkedHashMap<String, String[]> memberMap = new LinkedHashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String key = parts[0];
                    String[] values = new String[]{parts[0], parts[1], parts[2], parts[3], parts[4]};
                    memberMap.put(key, values);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Unable to open member file !!!");
            e.printStackTrace();
        }
        return memberMap;
    }

    public static boolean cmpMemberIc(String ic) {
        LinkedHashMap<String, String[]> memberMap = readFile();
        for (Map.Entry<String, String[]> entry : memberMap.entrySet()) {
            if (entry.getValue()[1].equals(ic)) {
                return true;
            }
        }
        return false;
    }

    public static boolean duplicateIC(String ic) {
        LinkedHashMap<String, String[]> memberMap = Member.readFile();
        for (Map.Entry<String, String[]> entry : memberMap.entrySet()) {
            String[] values = entry.getValue();
            for (String value : values) {
                if (value.contains(ic)) {
                    System.out.println("This ic already register as a member");
                    return true;
                }
            }
        }
        return false;
    }

    public static String getMemberId(String ic) {
        LinkedHashMap<String, String[]> memberMap = Member.readFile();
        String memberId = null;
        for (Map.Entry<String, String[]> entry : memberMap.entrySet()) {
            String key = entry.getKey();
            String[] values = entry.getValue();
            for (String value : values) {
                if (value.contains(ic)) {
                    return key;
                }
            }
        }
        return memberId;
    }

    public static void MemberMenu() {
        LinkedHashMap<String, String[]> memberData = Member.readFile();
        int opt = 0;
        do {
            System.out.println("""
                               
                           MEMBER MENU
                           1. Display
                           2. Register
                           3. Search
                           4. Top Up  
                           5. Return to Main Menu
                           """);
            System.out.print("Option > ");
            try {
                opt = input.nextInt();
                input.nextLine();

                switch (opt) {
                    case 1 ->
                        //display
                        display();
                    case 2 -> {
                        boolean isValid;
                        String icNo;
                        do {
                            System.out.print("\nEnter IC No : ");
                            icNo = input.nextLine();
                            isValid = validateIC(icNo);
                        } while (!isValid);
                        register(icNo);
                    }
                    //register
                    //register();
                    case 3 -> {
                        //search
                        int field = 0;
                        do {
                            System.out.println("""
                                               
                                               Select a field to search
                                               1. Member ID
                                               2. Member IC
                                               3. Return to Member Menu
                                               """);
                            System.out.print("Field > ");
                            try {
                                field = input.nextInt();
                                input.nextLine();

                                if (field < 1 || opt > 3) {
                                    System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 and 5" + ANSI_BLACK);
                                }
                            } catch (Exception ex) {
                                input.nextLine();
                                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                            }
                            search(field);
                        } while (field != 3);
                    }

                    case 4 -> {
                        //modify
                        TopUp();
                    }
                    case 5 -> {
                        //return
                        break;
                    }
                    default ->
                        System.out.println(ANSI_RED + "Invalid input, please enter a number between 1 to 5 !!!" + ANSI_BLACK);
                }
            } catch (Exception ex) {
                input.nextLine();
                System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
            }
        } while (opt != 5);
    }

    public static void display() {
        LinkedHashMap<String, String[]> memberData = Member.readFile();
        System.out.println("\nMember Info");
        for (int i = 0; i < 100; i++) {
            System.out.print("-");
        }
        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t\t%s\t\t%s\n", "Id", "Ic", "Name", "Joined Date", "Credit Amount");
        memberData.forEach((key, value) -> {
            System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
        });
    }

    static int count = 0;

    public static void search(int field) {
        LinkedHashMap<String, String[]> memberData = Member.readFile();
        switch (field) {
            case 1 -> {
                count = 0;
                System.out.print("Enter member's id : ");
                String Mid = input.nextLine();

                System.out.printf("\n\nMember Info about the ID %s\n", Mid);
                for (int i = 0; i < 100; i++) {
                    System.out.print("-");
                }
                System.out.printf("\n%s\t\t%s\t\t\t%s\t\t\t%s\t\t%s\n", "Id", "Ic", "Name", "Joined Date", "Credit Amount");

                memberData.forEach((key, value) -> {
                    if (key.equals(Mid)) {
                        System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
                        count++;
                    }
                });

                if (count == 0) {
                    System.out.printf("\nMember ID %s not found\n", Mid);
                } else {
                    System.out.println("");
                }
            }
            case 2 -> {
                count = 0;
                System.out.print("Enter member's ic : ");
                String Mic = input.nextLine();

                System.out.printf("\n\nMember Info about the IC No. %s\n", Mic);
                for (int i = 0; i < 100; i++) {
                    System.out.print("-");
                }
                System.out.printf("\n%s\t\t%s\t\t\t%s\t\t\t%s\t\t%s\n", "Id", "Ic", "Name", "Joined Date", "Credit Amount");

                memberData.forEach((key, value) -> {
                    if (value[1].equals(Mic)) {
                        System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4]);
                        count++;
                    }
                });

                if (count == 0) {
                    System.out.printf("\nMember IC %s not found\n", Mic);
                } else {
                    System.out.println("");
                }
            }
            case 3 -> {
                break;
            }
        }

    }

    static double TopUp = 0;
    static char sure;

    public static void TopUp() {
        count = 0;
        TopUp = 0;
        LinkedHashMap<String, String[]> memberData = Member.readFile();
        System.out.print("Enter member's ic : ");
        String Mic = input.nextLine();

        System.out.printf("\n\nMember Info about the IC No. %s\n", Mic);
        for (int i = 0; i < 100; i++) {
            System.out.print("-");
        }
        System.out.printf("\n%s\t\t%s\t\t\t%s\t\t\t%s\t\t%s\n", "Id", "Ic", "Name", "Joined Date", "Credit Amount");

        memberData.forEach((key, value) -> {
            if (value[1].equals(Mic)) {
                System.out.println(key + "\t\t" + value[1] + "\t\t" + value[2] + "\t\t" + value[3] + "\t\t" + value[4] + "\n\n");
                count++;
                do {
                    System.out.print("Top Up Amount (min RM 50, max 10000) > ");
                    try {
                        TopUp = input.nextDouble();
                        if (TopUp < 50) {
                            System.out.println(ANSI_RED + "Invalid input, Minimum Top Up Amount RM 50 !!!" + ANSI_BLACK);
                        } else if (TopUp > 10000) {
                            System.out.println(ANSI_RED + "Invalid input, Maximum Top Up Amount RM 10000 !!!" + ANSI_BLACK);
                        }
                    } catch (Exception ex) {
                        input.nextLine();
                        System.out.println(ANSI_RED + "Invalid input, please enter a valid integer !!!" + ANSI_BLACK);
                    }
                } while (TopUp < 50 || TopUp > 10000);

                do {
                    System.out.printf("\nConfirm Top Up credit amount RM %.2f with Member IC %s ?  (y = yes / n = no ) > ", TopUp, Mic);
                    sure = Character.toUpperCase(input.next().charAt(0));

                    if (sure != 'Y' && sure != 'N') {
                        System.out.println(ANSI_RED + "Invalid input, please enter y or n !!!" + ANSI_BLACK);
                    }
                } while (sure != 'Y' && sure != 'N');

                if (sure == 'Y') {
                    String updated = value[4];
                    double newValue = Double.parseDouble(updated);
                    newValue += TopUp;
                    String updatedValue = String.valueOf(newValue);
                    value[4] = updatedValue;
                    System.out.println("Successful Top Up !!!\n");
                } else {
                    System.out.println("Fail to Top Up !!!\n");
                }
            }
        });

        if (count == 0) {
            System.out.printf("\nMember IC %s not found\n", Mic);
        } else {
            TopUpMemberWriteFile(memberData);
        }
    }

    public static void TopUpMemberWriteFile(LinkedHashMap<String, String[]> memberData) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBER_FILE))) {
            for (Map.Entry<String, String[]> entry : memberData.entrySet()) {
                String memberID = entry.getKey();
                String[] memberInfo = entry.getValue();
                String line = memberID + "|" + memberInfo[1] + "|" + memberInfo[2] + "|" + memberInfo[3] + "|" + memberInfo[4];
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Unable to open member file");
            e.printStackTrace();
        }
    }
}
