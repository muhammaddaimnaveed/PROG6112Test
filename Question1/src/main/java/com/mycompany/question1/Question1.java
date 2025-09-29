/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.question1;

import java.util.Scanner;

/**
 *
 * @author daimm
 */
public class Question1 {

     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array containing all the batsmen.
        
        String[] batsmen = new String[] {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
        
        // Array containing all the stadiums.
        
        String[] stadiums = new String[] {"Kingsmead", "St Georges", "Wanderers"};
        
        // 2D Array to store runs scored by each batsman at each stadium.
        
        int[][] runs = new int[stadiums.length][batsmen.length];

        // Ask the user to input runs scored by each batsman in each stadium.
        
        System.out.println("Enter the number of runs scored by each batsman at each stadium:");

        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {                          
                System.out.print("Enter runs scored by " + batsmen[j] + " at " + stadiums[i] + ": ");
                runs[i][j] = sc.nextInt();}}
        

         // Prints the report title.
         
        System.out.println("**********************");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("**********************");

        // Prints the column headers (batsmen).
        
        System.out.printf("%-20s", "Stadium");
        for (int i = 0; i < batsmen.length; i++) {
            System.out.printf("%-20s", batsmen[i]);}
        
        System.out.println();

        // Prints each row of data (stadiums + runs scored).
        
        for (int i = 0; i < runs.length; i++) {
            System.out.printf("%-20s", stadiums[i]); 
            for (int j = 0; j < runs[i].length; j++) {
                System.out.printf("%-20d", runs[i][j]); 
            }
            System.out.println(); 
        }
        
        System.out.println("**********************");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("**********************");

       // Calculates the total runs per stadium and finds the stadium with the most runs.

        int highestTotal = Integer.MIN_VALUE;
        String stadiumWithMostRuns = "";
        
        for (int i = 0; i < runs.length; i++) {
            int total = 0;
            for (int j = 0; j < runs[0].length; j++) {
                total += runs[i][j];}
            
        System.out.println( stadiums[i] + ": " + total);
        
        if (total > highestTotal) {
            highestTotal = total;
            stadiumWithMostRuns = stadiums[i];}}
        
        System.out.println("STADIUM WITH THE MOST RUNS: " + stadiumWithMostRuns);}}


       
        
    

