import java.util.Scanner;

public class ticTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board [][] = new String[ROWS][COLS];

    private static Scanner in = new Scanner(System.in);


    // main
    public static void main(String[] args) {
        String currentPlayer = "X";
        int moveCount = 0;
        boolean gameDone = false;
        boolean playAgain = false;

        do {
            clearBoard();
            currentPlayer = "X";
            moveCount = 0;
            gameDone = false;

            while (!gameDone) {
                display();

                boolean validMove = false;
                int rowMove = 0, colMove = 0, rowIndex = 0, colIndex = 0;

                do {
                    rowMove = SafeInput.getRangedInt(in, "Player " + currentPlayer + " enter Row move ", 1, 3);
                    colMove = SafeInput.getRangedInt(in, "Player " + currentPlayer + " enter Column move ", 1, 3);

                    rowIndex = rowMove -1;
                    colIndex = colMove -1;

                    if (isValidMove(rowIndex, colIndex)) {
                        board[rowIndex][colIndex] = currentPlayer;
                        validMove = true;
                    } else {
                        System.out.println("\n That cell is already occupied, please enter a different move.\n");
                    }
                }while (!validMove);

                moveCount++;

                if (moveCount >= 5) {
                    if (isWin(currentPlayer)) {
                        display();
                        System.out.println("\n Player " + currentPlayer + " Won!");
                        gameDone = true;
                    }
                }

                if (!gameDone && moveCount == 9) {
                    if(isTie()){
                        display();
                        System.out.println("\n It's a Tie! ");
                        gameDone = true;
                    }
                }

                if (!gameDone) {
                    if (currentPlayer.equals("O")) {
                        currentPlayer = "X";
                    }else {
                        currentPlayer = "O";
                    }
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Play again?");
        } while (playAgain);

    }

        private static void clearBoard() {

        for (int r = 0; r < ROWS; r++){
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }

        } //

        private static void display() { // show grid
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    System.out.print(board[r][c]);

                    if (c < COLS - 1) {
                        System.out.print(" | ");
                    }
                }

                System.out.println();

                if (r < ROWS - 1) {
                    System.out.println("---------");
                }

                }
        }

    // cell empty check
    private static boolean isValidMove(int row, int col) {

        return board[row][col].equals(" ");
    }

    // col win
    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) &&
                board[1][c].equals(player) &&
                board[2][c].equals(player)) {

                return true;
            }
        }
        return false;
    }

    // row win
    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) &&
                board[r][1].equals(player) &&
                board[r][2].equals(player)) {
                return true; }
        }
        return false;

    }

    // diagonal win
    private static boolean isDiagnalWin(String player) {
        if (board[0][0].equals(player) &&
            board[1][1].equals(player) && //top left -> bottom right
            board[2][2].equals(player)) {
            return true; }

        if (board[0][2].equals(player) &&
            board[1][1].equals(player) && //top right -> bottom left
            board[2][0].equals(player)) {
            return true; }

        return false;
    }

    private static boolean isWin(String player) {
        if (isDiagnalWin(player) || isColWin(player) || isRowWin(player)) {
            return true;
        }

        return false; }
    // tie
    private static boolean isTie() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")){
                    return false;
                }
            }
        }
        return true; }

}