/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question2;

/**
 *
 * @author daimm
 */
public abstract class Cricket {
    
    // Variables created to store data.
    
    private String batsmensName;
    private String stadiumsName;
    private int totalRunsScored;
    
    // Constructor created to accept the data.
    
    public Cricket(String batsmensName, String stadiumsName, int totalRunsScored ) {
        this.batsmensName = batsmensName;
        this.stadiumsName = stadiumsName;
        this.totalRunsScored = totalRunsScored;}
    
    // Getter method for batsmens name.
    
    public String getbatsmensName() {
        return batsmensName;}

    // Getter method for stadiums name.
    
    public String getstadiumsName() {
        return stadiumsName;}

    // Getter method for total runs scored.
    
    public int gettotalRunsScored() {
        return totalRunsScored;}
   
    // Abstract method that subclasses must implement.
    
    public abstract void PrintCricket();}
   
    

