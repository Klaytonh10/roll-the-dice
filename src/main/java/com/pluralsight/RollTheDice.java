package com.pluralsight;

public class RollTheDice {
    public static void main(String[] args) {
        Dice dice = new Dice();

        int roll1, roll2;
        int twoCounter = 0;
        int fourCounter = 0;
        int sixCounter = 0;
        int sevenCounter = 0;

        for(int i = 0; i < 100; i++){
            roll1 = dice.roll();
            roll2 = dice.roll();
            int rollSum = roll1 + roll2;
            System.out.printf("Role %s:\t%s - %s\tSum: %s\n", i, roll1, roll2, rollSum);

            if(rollSum == 2){
                twoCounter++;
            } else if (rollSum == 4) {
                fourCounter++;
            } else if (rollSum == 6) {
                sixCounter++;
            } else if (rollSum == 7) {
                sevenCounter++;
            }
        }
        System.out.printf("\nYou rolled:\n%d twos\n%d fours\n%d sixes\n%d sevens", twoCounter, fourCounter, sixCounter, sevenCounter);
    }
}
