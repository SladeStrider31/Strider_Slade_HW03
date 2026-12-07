import java.util.Scanner;

public class TicTacToe
{
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        boolean playAgain;

        do
        {
            clearBoard();
            String player = "X";
            boolean gameOver = false;

            while (!gameOver)
            {
                display();

                int row;
                int col;

                do
                {
                    row = SafeInput.getRangedInt(in,
                            "Player " + player + " enter row (1-3)", 1, 3) - 1;

                    col = SafeInput.getRangedInt(in,
                            "Player " + player + " enter column (1-3)", 1, 3) - 1;

                    if (!isValidMove(row, col))
                    {
                        System.out.println("That position is already taken. Try again.");
                    }

                } while (!isValidMove(row, col));

                board[row][col] = player;

                if (isWin(player))
                {
                    display();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                }
                else if (isTie())
                {
                    display();
                    System.out.println("The game is a tie!");
                    gameOver = true;
                }
                else
                {
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Play again?");

        } while (playAgain);

        System.out.println("Thanks for playing!");
    }

    private static void clearBoard()
    {
        for (int r = 0; r < ROW; r++)
        {
            for (int c = 0; c < COL; c++)
            {
                board[r][c] = " ";
            }
        }
    }

    private static void display()
    {
        System.out.println();

        for (int r = 0; r < ROW; r++)
        {
            System.out.println(" " + board[r][0] + " | " +
                    board[r][1] + " | " + board[r][2]);

            if (r < ROW - 1)
            {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    private static boolean isValidMove(int row, int col)
    {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player)
    {
        return isRowWin(player) ||
                isColWin(player) ||
                isDiagonalWin(player);
    }

    private static boolean isRowWin(String player)
    {
        for (int r = 0; r < ROW; r++)
        {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player))
            {
                return true;
            }
        }

        return false;
    }

    private static boolean isColWin(String player)
    {
        for (int c = 0; c < COL; c++)
        {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player))
            {
                return true;
            }
        }

        return false;
    }

    private static boolean isDiagonalWin(String player)
    {
        return (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
                ||
                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    private static boolean isTie()
    {
        for (int r = 0; r < ROW; r++)
        {
            for (int c = 0; c < COL; c++)
            {
                if (board[r][c].equals(" "))
                {
                    return false;
                }
            }
        }

        return true;
    }
}