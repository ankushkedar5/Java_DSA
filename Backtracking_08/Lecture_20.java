package Backtracking_08;

import java.util.ArrayList;
import java.util.List;

public class Lecture_20 {

    // Example of Backtracking - permutations problem
    static void backtracking(String str, String permutation) {
        if (str.length() == 0) {
            System.out.println(permutation);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i + 1);
            backtracking(newStr, permutation + currentChar);
        }
    }

    // N-Queen Problem
    public static void saveBoard(char[][] board, List<List<String>> allBoards) {
        List<String> newBoard = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            String row = "";
            for (int j = 0; j < board.length; j++) {
                row += board[i][j];
            }
            newBoard.add(row);
        }
        allBoards.add(newBoard);
    }

    public static boolean isSafe(int row, int col, char[][] board) {
        // check virtically
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // check horizontally
        for (int j = 0; j < board.length; j++) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }

        // check top-left on diagonal
        int i = row;
        int j = col;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j--;
        }

        // check top-right on diagonal
        i = row;
        j = col;
        while (i >= 0 && j < board.length) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j++;
        }

        // check bottom-left on diagonal
        i = row;
        j = col;
        while (i < board.length && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i++;
            j--;
        }

        // check bottom-right on diagonal
        i = row;
        j = col;
        while (i < board.length && j < board.length) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i++;
            j++;
        }

        return true;
    }

    public static void helperQueen(char[][] board, List<List<String>> allBoards, int col) {
        if (col == board.length) {
            saveBoard(board, allBoards);
            return;
        }

        for (int i = 0; i < board.length; i++) {
            if (isSafe(i, col, board)) {
                board[i][col] = 'Q';
                helperQueen(board, allBoards, col + 1);
                board[i][col] = '.';
            } else {
                board[i][col] = '.';
            }
        }
    }

    public static List<List<String>> nQueen(int n) {
        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        helperQueen(board, allBoards, 0);
        return allBoards;
    }

    public static void main(String args[]) {

        backtracking("ABC", "");

        System.out.println(nQueen(5));
    }
}
