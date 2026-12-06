/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment6;

/**
 *
 * @author DTC
 */
import java.util.Scanner;

public class player {
    private String name;
    
    public void setName(String newName){
        this.name = newName;
    }
    
    public void write(String msg){
        System.out.printf("%s> %s\n", this.name, msg);
    }
    
    public void write(){
        System.out.printf("%s> ", this.name);
    }
    
    public int[] create(){
        int[] pegs = new int[4];
        int pegPtr = 0;
        Scanner val = new Scanner(System.in);
        System.out.println("Game> Please choose four colored pegs. (Red, Green, Blue, Yellow, Violet, Orange)");
        while (pegPtr < 4) {
            this.write();
            String input = val.next();
            //convert the strings to integers for storage
            switch (input) {
                case "red":
                    pegs[pegPtr] = 2;
                    pegPtr++;
                    break;
                case "green":
                    pegs[pegPtr] = 3;
                    pegPtr++;
                    break;
                case "blue":
                    pegs[pegPtr] = 4;
                    pegPtr++;
                    break;
                case "yellow":
                    pegs[pegPtr] = 5;
                    pegPtr++;
                    break;
                case "violet":
                    pegs[pegPtr] = 6;
                    pegPtr++;
                    break;
                case "orange":
                    pegs[pegPtr] = 7;
                    pegPtr++;
                    break;
                case "Red":
                    pegs[pegPtr] = 2;
                    pegPtr++;
                    break;
                case "Green":
                    pegs[pegPtr] = 3;
                    pegPtr++;
                    break;
                case "Blue":
                    pegs[pegPtr] = 4;
                    pegPtr++;
                    break;
                case "Yellow":
                    pegs[pegPtr] = 5;
                    pegPtr++;
                    break;
                case "Violet":
                    pegs[pegPtr] = 6;
                    pegPtr++;
                    break;
                case "Orange":
                    pegs[pegPtr] = 7;
                    pegPtr++;
                    break;
                default:
                    System.out.println("Game> Please enter a valid color.");
            }
        }
        return pegs;
    }
}