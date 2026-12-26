package Recursion_07;

import java.util.HashSet;
import java.util.Set;

public class Lecture_18 {

    // Q1. Tower of Hanoi - Transfer n disks from source to destination over 3 towers.
    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if(n == 1) {         // base case
            System.out.println("    Transfer disk "+n+" from "+src+" to "+dest);    // transfer nth disk from src to dest
            return;
        }

        // transfer top n-1 from src to helper using dest as 'helper'
        towerOfHanoi(n-1, src, dest, helper);

        // transfer nth disk from src to dest
        System.out.println("    Transfer disk "+n+" from "+src+" to "+dest);

        // transfer n-1 from helper to dest using src as 'helper'
        towerOfHanoi(n-1, helper, src, dest);
    }

    // Q2. Print a string in reverse.
    public static void reverseStr(String str, int idx) {
        if(idx == -1) return;
        System.out.print(str.charAt(idx));
        reverseStr(str, idx-1);
    }

    // Q3. Find the occurrence of the first and last occurrence of an element using recursion.
    public static int first = -1;
    public static int last = -1;
    public static void getIndices(String str, int idx, char element) {
        if(idx == str.length()) {
            if(last == -1) last = first;
            System.out.println("    First occurence of "+element+" is: "+first);
            System.out.println("    Last occurence of "+element+" is: "+last);
            return;
        }

        if(str.charAt(idx) == element) {
            if(first == -1) {
                first = idx;
            }
            else {
                last = idx;
            }
        }
        getIndices(str, idx+1, element);
    }

    // Q4. Check if an array is sorted (strictly increasing). - O(n)
    public static boolean isSorted(int[] arr, int idx) {
        if(idx == arr.length) {
            return true;
        }
        if(arr[idx] <= arr[idx-1]) return false;
        return isSorted(arr, idx+1);
    }

    // Q5. Move all ‘x’ to the end of the string. - O(n)
    public static void addX(String str, int idx, String newStr, int count) {
        if(idx == str.length()) {
            while(count > 0) {
                newStr += 'x';
                count--;
            }
            System.out.println("new string with all 'x' at last is: "+newStr);
            return;
        }

        char currrentChar = str.charAt(idx);
        if(currrentChar == 'x') {
            count++;
        }
        else {
            newStr += currrentChar;
        }

        addX(str, idx+1, newStr, count);
    }

    // Q6. Remove duplicates in a string.
    public static boolean[] map = new boolean[26];
    public static void removeDupli(String str, int idx, String newStr) {
        if(idx == str.length()-1) {
            System.out.println("String with all unique charecters is: "+newStr);
            return;
        }

        char currentChar = str.charAt(idx);
        int position = currentChar - 'a';
        if(map[position] == false) {
            map[position] = true;
            newStr += currentChar;
        }
        
        removeDupli(str, idx+1, newStr);
    }

    // Q7. Print all the subsequences of a string.
    public static void subsequences(String str, int idx, String newStr) {
        // Base case: reached end of string
        if(idx == str.length()) {
            System.out.println("    "+newStr);
            return;
        }

        // Choice 1: Include current character (choose)
        subsequences(str, idx+1, newStr + str.charAt(idx));

        // Choice 2: Skip current character (not choose)
        subsequences(str, idx+1, newStr);
    }

    // Q8. Print all unique subsequences of a string.
    static Set<String> set = new HashSet<>();
    public static void uniqSubsequences(String str, int idx, String newStr) {
        // Base case: reached end of string
        if(idx == str.length()) {
            if(set.add(newStr)) {    // checks unique subsequences
                System.out.println("    "+newStr);
            }
            return;
        }

        // Choice 1: Include current character (choose)
        uniqSubsequences(str, idx+1, newStr + str.charAt(idx));

        // Choice 2: Skip current character (not choose)
        uniqSubsequences(str, idx+1, newStr);
    }

    // Q9. Print keypad combination.
    static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static void keypadCombination(String nums, int idx, String combinations) {
        if(idx == nums.length()) {
            System.out.println("    " + combinations);
            return;
        }

        char currentChar = nums.charAt(idx);
        String mapping = keypad[currentChar - '0'];

        for(int i=0; i<mapping.length(); i++) {
            keypadCombination(nums, idx+1, combinations + mapping.charAt(i));
        }
    }

    public static void main(String args[]) {
        int n = 4;
        System.out.println("Tower of Hanoi for "+n+" Disks: ");
        towerOfHanoi(n, "Source", "Helper", "Destination");

        String str = "Ankush";
        System.out.print("\nReversed string is: ");
        reverseStr(str, str.length()-1);

        System.out.println("\n\nGet first and last occurence indices: ");
        getIndices("abaacdaefaah", 0, 'a');

        int[] arr = {1, 4, 6, 7, 8, 10, 13, 23};
        System.out.println("\nThe given array {1, 4, 6, 7, 8, 10, 13, 23} is sorted ?: "+isSorted(arr, 1));

        System.out.println();
        addX("axbcxxd", 0, "", 0);

        System.out.println();
        removeDupli("abbccda", 0, "");

        System.out.println("\nAll possible subsequences of given string are: ");
        subsequences("abc", 0, "");

        System.out.println("\nAll unique subsequences of given string are: ");
        uniqSubsequences("aaa", 0, "");

        System.out.println("\nAll keypad combinations of given number string are: ");
        keypadCombination("23", 0, "");
    } 
}
