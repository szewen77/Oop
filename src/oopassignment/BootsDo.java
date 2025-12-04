/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

/**
 *
 * @author USER
 */
import java.util.Scanner;
import java.io.*;
import java.util.*;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class BootsDo {

    static Scanner input = new Scanner(System.in);
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLACK = "\u001B[0m";
    
    public static void main(String[] args) throws IOException {
        
        BootsDotDo_Logo();
        login_Menu.login();

    }

    public static void BootsDotDo_Logo(){
        String purple = "\u001B[35m"; // 
        String resetColor = "\u001B[0m"; // Reset color to default
        System.out.println(purple + ".-. .-')                             .-') _     .-')      _ .-') _                                               .-') _               ('-.   .-') _    ");
        System.out.println(purple + "\\  ( OO )                           (  OO) )   ( OO ).   ( (  OO) )                                             (  OO) )            _(  OO) (  OO) )  ");
        System.out.println(purple + " ;-----.\\  .-'),-----.  .-'),-----. /     '._ (_)---\\_)   \\     .'_  .-'),-----.        .-'),-----.  ,--. ,--.  /     '._ ,--.     (,------./     '._ ");
        System.out.println(purple + " | .-.  | ( OO'  .-.  '( OO'  .-.  '|'--...__)/    _ |    ,`'--..._)( OO'  .-.  '      ( OO'  .-.  ' |  | |  |  |'--...__)|  |.-')  |  .---'|'--...__)");
        System.out.println(purple + " | '-' /_)/   |  | |  |/   |  | |  |'--.  .--'\\  :` `.    |  |  \\  '/   |  | |  |      /   |  | |  | |  | | .-')'--.  .--'|  | OO ) |  |    '--.  .--' ");
        System.out.println(purple + " | .-. `. \\_) |  |\\|  |\\_) |  |\\|  |   |  |    '..`''.)   |  |   ' |\\_) |  |\\|  |      \\_) |  |\\|  | |  |_|( OO )  |  |   |  |`-' |(|  '--.    |  |    ");
        System.out.println(purple + " | |  \\  |  \\ |  | |  |  \\ |  | |  |   |  |   .-._)   \\   |  |   / :  \\ |  | |  |        \\ |  | |  | |  | | `-' /  |  |  (|  '---.' |  .--'    |  |   ");
        System.out.println(purple + " | '--'  /   `'  '-'  '   `'  '-'  '   |  |   \\       /.-.|  '--'  /   `'  '-'  '         `'  '-'  '('  '-'(_.-'   |  |   |      |  |  `---.   |  |    ");
        System.out.println(purple + " `------'      `-----'      `-----'    `--'    `-----' `-'`-------'      `-----'            `-----'   `-----'      `--'   `------'  `------'   `--'   ");
        System.out.println(resetColor);
        System.out.println("\nWelcome to Boots.Do");
    }
    
     public static void clearJavaConsoleScreen() {
        try {
            Robot rob = new Robot();
            try {
                rob.keyPress(KeyEvent.VK_CONTROL); // press "CTRL"
                rob.keyPress(KeyEvent.VK_L); // press "L"
                rob.keyRelease(KeyEvent.VK_L); // unpress "L"
                rob.keyRelease(KeyEvent.VK_CONTROL); // unpress "CTRL"
                Thread.sleep(10); // add delay in milisecond, if not there will automatically stop after clear
            } catch (InterruptedException e) {
                //;e.printStackTrace();
            }
        } catch (AWTException e) {
            //e.printStackTrace();
        }
        double[] num = new double[100];
        for(int i = 0; i < num.length; i++){
            
        }
    }
}
