/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question2;

/**
 *
 * @author daimm
 */
public class CricketRunsScored {
    
    public class CricketRunScored extends Cricket {
    
    // Constructor to accept data from user input.
    
    public CricketRunScored(String batsmensName, String stadiumsName, int totalRunsScored ) {
        super(batsmensName, stadiumsName, totalRunsScored); }

    // Implementing the PrintCricket method.
    
    @Override
    public void PrintCricket() {
        System.out.println("*****************************" );
        System.out.println("CRICKET PLAYER: " + getbatsmensName());
        System.out.println("STADIUM: " + getstadiumsName());
        System.out.println("TOTAL RUNS SCORED:" + gettotalRunsScored());
        System.out.println("*****************************" );}}}
