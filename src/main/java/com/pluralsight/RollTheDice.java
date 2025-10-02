package com.pluralsight;

public class RollTheDice {
    public static void main(String[] args) {
        Dice dice = new Dice();

        int roll1, roll2, count2, count4, count6, count7;

        for(int i = 0; i < 100; i++){
            roll1 = dice.roll();
            roll2 = dice.roll();
            System.out.printf("Role %s:\t%s - %s\tSum: %s\n", i, roll1, roll2, roll1 + roll2);
        }
    }
}
