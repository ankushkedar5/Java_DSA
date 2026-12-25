package Recursion_07;

public class Lecture_17 {

    // Q1. Print numbers from 5 to 1.
    public static void printNumsDecending(int n) {
        if(n == 0) return;
        System.out.print(n + " ");
        printNumsDecending(n - 1);
    }

    // Q2. Print numbers from 1 to 5.
    public static void printNumsAscending(int n) {
        if(n == 6) return;
        System.out.print(n + " ");
        printNumsAscending(n + 1);
    }

    // Q3. Print the sum of first n natural numbers.
    public static int sum(int n) {
        if(n == 0) return 0;
        return n + sum(n - 1);
    }

    // Q4. Print factorial of a number n.
    public static void factorial(int n, int i, int fact) {
        if(i == n) {
            fact = fact * i;
            System.out.println(fact);
            return;
        }

        fact = fact * i;
        factorial(n, i + 1, fact);
    }

    // Factorial with return type
    public static int factorial(int n) {
        if(n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n-1);
    }

    // Q5. Print the fibonacci sequence till nth term.
    public static void fibonacciSeries(int a, int b, int n) {
        if(n == 2) return;
        int c = a + b;
        System.out.print(c + " ");
        fibonacciSeries(b, c, n - 1);
    }

    // Q6. Print x^n (with stack height = n)
    public static int calcPowerN(int x, int n) {
        if(n == 0) return 1;
        return x * calcPowerN(x, n-1);
    }

    // Q7. Print x^n (with stack height = logn) --Optimized way 
    public static int calcPowerlogN(int x, int n) {
        if(n == 0) return 1;

        int half = calcPowerlogN(x, n/2);

        if(n % 2 == 0) {
            return half * half;
        }
        else {
            return x * half * half;
        }
    }


    public static void main(String[] args) {

        System.out.print("Decending Nums: ");
        printNumsDecending(5);
        System.out.print("\nAscending Nums: ");
        printNumsAscending(1);

        System.out.println();

        System.out.println("\nSum of first 10 natural no is: "+sum(10));

        System.out.print("\nFactorial of 5 is: ");
        factorial(5, 1, 1);

        System.out.print("Factorial of 5 using return type is: " + factorial(5));
        

        int a = 0, b = 1;
        System.out.println();
        System.out.print("\nFibonacci sequence till 10 term is: ");
        System.out.print(a + " " + b + " ");
        fibonacciSeries(a, b, 10);

        System.out.println();
        System.out.println("\n5th Power of 2 using call stack height n is: " + calcPowerN(2, 5));

        System.out.println("5th Power of 2 using call stack height logn is: " + calcPowerlogN(2, 5));
        
    }
}