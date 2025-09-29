/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.question2;


import java.util.Scanner;

/**
 *
 * @author daimm
 */

public class RunApplication {
    

    public static void main(String[] args) {
         
        // Create a Scanner object to take user input.
        
        Scanner scanner = new Scanner(System.in);

        // Taking user input.
        
        System.out.print("The cricketer name: ");
        String batsmenName = scanner.nextLine(); 

        System.out.print("Enter the stadium: ");
        String stadiumName = scanner.nextLine();  
        
        System.out.print("Enter the total runs scored by " + batsmenName + " at " + stadiumName);
        int totalRunsScored = scanner.nextInt();

        // Creating an object of SpeedingFines3 and passing user input to the constructor.

        CricketRunScored runsScoredReport = new CricketRunScored(batsmenName, stadiumName, totalRunsScored );

        // Print the final details
        
        runsScoredReport.PrintCricket();
    }
}

