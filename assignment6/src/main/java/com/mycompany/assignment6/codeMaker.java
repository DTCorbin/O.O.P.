/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment6;

/**
 *
 * @author DTC
 */
import java.util.Random;
import java.time.Instant;

public class codeMaker extends player {
    codeMaker() {
        this.setName("CodeMaker");
    }
    //polymorphism to implement automatic code generation
    public int[] create(){
        int [] pegs = new int[4];
        Instant time = Instant.now();
        long seed = time.getEpochSecond();
        Random rand = new Random();
        rand.setSeed(seed);
        
        for (int i = 0; i < 4; i++){
            pegs[i] = rand.nextInt(6)+ 2;
        }
        return pegs;
    }
    public boolean check(int[]key, int[] guess){
       int[] feedback = new int[2];
       int[] keyPlace = {1,1,1,1};
       int[] guessPlace = {1,1,1,1};
       //scan for black pins
       for (int i = 0; i < key.length; i++){
           if (guess[i] == key[i]) {
               feedback[0]++;
               keyPlace[i] = guessPlace[i] = 0;
           }
       }
       //scan for white pins
       for (int i = 0; i < key.length; i++){
            for (int j = 0; j < key.length; j++) {
                if (guess[i] == key[j] && guessPlace[i] != 0 && keyPlace[j] != 0 && i != j){
                    feedback[1]++;
                    keyPlace[j] = guessPlace[i] = 0;
                }
            }
        }
       
       //construct response
       String answer = "";
       for (int i = 0; i < feedback[1]; i++) {
           answer += "White ";
       }
       for (int i = 0; i < feedback[0]; i++) {
           answer += "Black ";
       }
       this.write(answer);
       
       //detect a correct code
       if (feedback[0] == 4) {
           return true;
       } else{
           return false;
       }
    }
}
