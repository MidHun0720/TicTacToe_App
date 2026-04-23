package org.example;

public class UC8 {
    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's turn");
            } else {
                System.out.println("Computer's turn");
            }

            boolean win = false;
            boolean draw = false;

            if (win || draw) {
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn;
            }
        }

        System.out.println("Game Over");
    }
}
