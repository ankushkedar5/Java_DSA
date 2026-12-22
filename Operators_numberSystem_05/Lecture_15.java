package Operators_numberSystem_05;
import java.util.Scanner;

public class Lecture_15 {

    // Bit Manipulation
    // 1. Get Bit
    // 2. Set Bit
    // 3. Clear Bit
    // 4. Update Bit

    // 1. Get Bit
    public static void getBit(int n, int poss) {
        // System.out.println("Get Bit Operation");
        int bitMask = 1 << poss;

        if ((bitMask & n) == 0) {
            System.out.println("Bit at possition " + poss + " is ZERO");
        } else {
            System.out.println("Bit at Possition " + poss + " is ONE");
        }
    }

    // 2. Set Bit
    public static void setBit(int n, int poss) {
        System.out.print("Before Operation: ");
        getBit(n, poss);

        int bitMask = 1 << poss;
        int newN = bitMask | n;

        System.out.print("After Operation: ");
        getBit(newN, poss);

        System.out.println("The n = " + n + " becomes " + newN);
    }

    // 3. Clear Bit 
    public static void clearBit(int n, int poss) {
        System.out.print("Before Operation: ");
        getBit(n, poss);

        int bitMask = 1 << poss;
        int maskComp = ~ bitMask;
        int newN = maskComp & n;
        
        System.out.print("After Operation: ");
        getBit(newN, poss);

        System.out.println("The n = " + n + " becomes " + newN);
    }

    // 4. Update Bit
    public static void updateBit(int n, int poss, Scanner sc) {
        System.out.print("Enter in which you have to update a Bit (0 / 1): ");
        int updateTo = sc.nextInt();
        if(updateTo == 1) {
            setBit(n, poss);
        }
        else {
            clearBit(n, poss);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        System.out.print("Enter a Position of a Bit: ");
        int poss = sc.nextInt();

        System.out.println("\nGet Bit Operation");
        getBit(n, poss);

        System.out.println("\nSet Bit Operation");
        setBit(n, poss);

        System.out.println("\nClear Bit Operation");
        clearBit(n, poss);

        System.out.println("\nUpdate Bit Operation");
        updateBit(n, poss, sc);
    }
}