/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.assignment6;

/**
 *
 * @author DTC
 */
import java.util.Scanner;

public class Assignment6 {

    public static void main(String[] args) {
        //start screen
        Scanner strt = new Scanner(System.in);  
        System.out.println("Mastermind\n\nPress Enter to start the game.\nPress any other key to quit.");
        String opt = strt.nextLine();
        if (!opt.contentEquals("")) System.exit(0);
        
        //initialize player objects
        codeMaker maker = new codeMaker();
        codeBreaker breaker = new codeBreaker();
        
        //create the key
        maker.write("Creating Key...");
        int [] key = maker.create();
        maker.write("The key has been created.");
        
        //Game loop
        
        //player makes their guesses and the code maker checks them
        int round = 0;
        while (round < 10) {
            System.out.printf("Game> Round %d of 10\n", round + 1);
            int[] guess = breaker.create();
            boolean check = maker.check(key, guess);
            if (check) {
                System.out.println("Game> The code has been broken!");
                System.out.printf("Game> %d points have been awarded to the Code Maker", round + 1);
                System.exit(0);
            }
            round++;
            if (round == 10 && !check){
                System.out.println("Game> The code has not been broken!");
                System.out.printf("Game> %d points have been awarded to the Code Maker", round + 3);
                System.exit(0);
            }
        }
    }
}
