package Sortings_06;
import java.util.Scanner;

public class Lecture_16 {

    // Sorting Algorithams 
    // 1. Bubble Sort
    // 2. Selection Sort
    // 3. Insertion Sort

    // 1. Bubble Sort - Ascending order
    public static int[]  bubbleSort(int[] arr) {

        for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr.length-1-i; j++) {

                if(arr[j] > arr[j+1]) {

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    // 2. Selection Sort - Ascending Order
    public static int[] selectionSort(int[] arr) {

        for(int i=0; i<arr.length-1; i++) {
            int minIdx = i;
            for(int j=i+1; j<arr.length; j++) {

                if(arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
        return arr;
    }

    // 3. Insertion Sort - Ascending Order
    public static int[] insertionSort(int[] arr) {

        for(int i=1; i<arr.length; i++) {
            int current = arr[i];
            int j = i-1;
            while(j >= 0 && current < arr[j]) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }
        return arr;
    }

    // Prints Given Array
    public static void Print(int[] arr) {

        for(int num : arr) {
            System.out.print(num +", ");
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.print("Enter Elements: ");
        for(int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }

        // System.out.print("\nSorted Array Using Bubble Sort-Ascending Order: ");
        // Print(bubbleSort(arr));

        // System.out.print("\nSorted Array Using Selection Sort-Ascending Order: ");
        // Print(selectionSort(arr));

        System.out.print("\nSorted Array Using Insertion Sort-Ascending Order: ");
        Print(insertionSort(arr));

        sc.close();
    }
}
