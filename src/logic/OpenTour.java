package logic;

import DataStructures.Position;
import ui.KnightsTourDisplay;
import java.util.ArrayList;
import java.util.Random;

/**
 * This is the logic for an Open Knight's Tour
 * In an open tour, the knight must visit every square exactly once without visiting the same square twice
 */
public class OpenTour {
    // N represents the size of the board (8x8)
    private final int N = 8;
    // Arrays representing the 8 possible moves for a knight
    //These 2 arrays work together to create the L-Shaped move for a knight
    private final int[] xMove = {2, 1, -1, -2, -2, -1, 1, 2};
    private final int[] yMove = {1, 2, 2, 1, -1, -2, -2, -1};

    private Random random;
    private KnightsTourDisplay display;

    public OpenTour(KnightsTourDisplay display) {
        this.random = new Random();
        this.display = display;
    }

    /**
     * Utility method to check if a specific square is a valid next move. It must be within the 8x8 boundaries and not yet visited
     */
    private boolean isSafe(int x, int y, int[][] board) {
        return (x >= 0 && x < N && y >= 0 && y < N && board[x][y] == 0);
    }

    /**
     * Scans all 8 possible directions from the current knight's coordinate and returns a list of all currently valid squares
     */
    private ArrayList<Position> getValidMoves(int x, int y, int[][] board) {
        ArrayList<Position> validMoves = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            int nextX = x + xMove[i];
            int nextY = y + yMove[i];
            if (isSafe(nextX, nextY, board)) {
                validMoves.add(new Position(nextX, nextY));
            }
        }
        return validMoves;
    }

    /**
     * Creates a blank board, picks a random starting position and calls the solve method
     */
    public void run() {
        int[][] board = new int[N][N];
        // Selects a random square to start off
        int startX = random.nextInt(N);
        int startY = random.nextInt(N);

        if (solve(startX, startY, 1, board)) {
            display.printMessage("Success! Full Open Tour completed.");
        } else {
            display.printMessage("No solution found!");
        }

        display.setStartButtonEnabled(true);
    }

    /**
     * Attempts to find an open path using a Depth First Search, Warnsdorff's Rule, and Backtracking
     * This is a recursive algorithm
     */
    private boolean solve(int x, int y, int moveCount, int[][] board) {
        // Mark the current square and update the visual UI
        board[x][y] = moveCount;
        display.updateBoard(board, x, y);
        display.logMove(moveCount, x, y);

        // Pause thread to allow the user to watch the animation
        try { Thread.sleep(200); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        // If we reach 64 moves, the open tour is successful
        if (moveCount == N * N) {
            return true;
        }

        // Fetch all possible onward moves
        ArrayList<Position> validMoves = getValidMoves(x, y, board);

        // Sort the valid moves so the knight always tries squares with the fewest onward options first
        validMoves.sort((p1, p2) -> {
            int onward1 = getValidMoves(p1.x, p1.y, board).size();
            int onward2 = getValidMoves(p2.x, p2.y, board).size();
            return Integer.compare(onward1, onward2);
        });

        for (Position nextMove : validMoves) {
            if (solve(nextMove.x, nextMove.y, moveCount + 1, board)) {
                return true;
            }
            // Visually show the knight stepping backward if the path ahead failed
            display.updateBoard(board, x, y);
            try { Thread.sleep(200); } catch (Exception e) {}
        }

        board[x][y] = 0;

        // None of the available moves led to a solution so we Un-mark the board, remove the UI log, and step backward to try a new variation.
        display.removeLog(moveCount);
        return false;
    }
}