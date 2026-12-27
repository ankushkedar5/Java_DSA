package Recursion_07;

public class Lecture_19 {

    // Q1. Print all the permutations of a string.
    public static void permutations(String str, String permutation) {
        if(str.length() == 0) {
            System.out.println("    " + permutation);
            return;
        }

        for(int i=0; i<str.length(); i++) {
            char currentChar = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i+1);
            permutations(newStr, permutation + currentChar);
        }
    }

    // Q2. Count total paths in a maze to move (0,0) to (n,m) -Rules we can only move right or downwards
    static int count = 0;
    public static void paths(int n, int m, int i, int j) {
        if(i == n-1 && j == m-1) {
            count++;
            return;
        }

        // for right 
        if(j < m - 1) {
            paths(n, m, i, j+1);
        }

        // for downwards
        if(i < n - 1) {
            paths(n, m, i+1, j);
        }
    }

    // Q3. Place Tiles of size 1xM in a floor of size NxM
    public static int placeTiles(int n, int m) {
        if(n == m) {
            return 2;
        }
        if(n < m) return 1;

        // for horizontaly 
        int horizontal = placeTiles(n-1, m);

        // for verttically 
        int vertical = placeTiles(n-m, m);

        return horizontal + vertical;

    }

    // Q4. Find the number of ways in which you can invite n people to your party, single or in pairs.
    public static int invitePeoples(int n) {
        if(n <= 1) {
            return 1;
        }
        // invite as single 
        int single = invitePeoples(n-1);

        // invite as pair
        int pair = (n-1) * invitePeoples(n-2);
        return single + pair;
    }

    // Q5. Print all the subsets of a set of first n natural numbers
    public static void subsets(int n, String subset) {
        if(n == 0) {
            System.out.println("    " + subset);
            return;
        }

        // include current
        subsets(n-1, subset+n);

        // skip current
        subsets(n-1, subset);
    }

    public static void main(String args[]) {
        System.out.println("All permutations of given string are: ");
        permutations("abc", "");

        System.out.print("\nAll Possible paths to reach (N,M) are: ");
        paths(3, 3, 0, 0);
        System.out.println(count);

        System.out.println("\nAll possible ways to place 1xM tile on NxM floor are: " + placeTiles(4, 2));

        System.out.println("\nTotal ways to invite n peoples single or in pairs are: " + invitePeoples(4));

        System.out.println("\nAll Possible subsets are: ");
        subsets(3, "");
        
    }
}
