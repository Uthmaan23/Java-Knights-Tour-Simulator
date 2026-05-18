package logic;

import DataStructures.Position;
import ui.KnightsTourDisplay;
import java.util.ArrayList;
import java.util.Random;

/**
 * This is the logic for Closed Knight's Tour
 * In a closed tour, the knight must visit every square exactly once and the knight should be able to visit the first square from the final square
 * This class makes use of a recursive backtracking algorithm to solve the tour
 */
public class ClosedTour {
    // N represents the size of the board (8x8)
    private final int N = 8;

    // Arrays representing the 8 possible moves for a knight
    private final int[] xMove = {2, 1, -1, -2, -2, -1, 1, 2};
    private final int[] yMove = {1, 2, 2, 1, -1, -2, -2, -1};

    private Random random;
    private KnightsTourDisplay display;

    // We use this to keep track of the starting position
    private int startX;
    private int startY;

    public ClosedTour(KnightsTourDisplay display) {
        this.random = new Random();
        this.display = display;
    }

    /**
     * Utility method to check if a specific square is a valid next move It must be within the 8x8 boundaries and not yet visited
     */
    private boolean isSafe(int x, int y, int[][] board) {
        return (x >= 0 && x < N && y >= 0 && y < N && board[x][y] == 0);
    }

    /**
     * Checks if the starting square(Move 1) still has at least one unvisited valid move.
     * If the starting square is completely blocked off its impossible to complete the closed tour so we try a different path
     */
    private boolean canCloseTour(int[][] board) {
        for (int i = 0; i < 8; i++) {
            int nx = startX + xMove[i];
            int ny = startY + yMove[i];
            if (isSafe(nx, ny, board)) {
                return true;
            }
        }
        return false;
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
        this.startX = random.nextInt(N);
        this.startY = random.nextInt(N);

        if (solve(startX, startY, 1, board)) {
            display.printMessage("Success! Full Closed Tour completed. The final square loops to the start!");
        } else {
            display.printMessage("No solution found!");
        }

        display.setStartButtonEnabled(true);
    }

    /**
     * Attempts to find a closed path using a Depth First Search, Warnsdorff's Rule, and Backtracking
     * This is a recursive algorithm
     */
    private boolean solve(int x, int y, int moveCount, int[][] board) {
        // Mark the current square and update the visual UI
        board[x][y] = moveCount;
        display.updateBoard(board, x, y);
        display.logMove(moveCount, x, y);

        // Pause thread to allow the user to watch the animation
        try { Thread.sleep(50); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        // Checks if the starting square is available from the final square
        if (moveCount == N * N) {
            // dx and dy is the horizontal and vertical block distance between the current position and starting position
            int dx = Math.abs(x - startX);
            int dy = Math.abs(y - startY);
            // Validate if the starting square is accessible from the final square
            if ((dx == 1 && dy == 2) || (dx == 2 && dy == 1)) {
                return true;
            }
            board[x][y] = 0;
            display.removeLog(moveCount);
            return false;
        }

        // Abort this entire path if the start square(Move 1) is completely blocked off
        if (moveCount < (N * N) - 1) {
            if (!canCloseTour(board)) {
                board[x][y] = 0;
                display.removeLog(moveCount);
                return false;
            }
        }

        // Fetch all possible onward moves
        ArrayList<Position> validMoves = getValidMoves(x, y, board);

        // Sort the valid moves so the knight always tries squares with the fewest onward options first
        validMoves.sort((p1, p2) -> {
            int onward1 = getValidMoves(p1.x, p1.y, board).size();
            int onward2 = getValidMoves(p2.x, p2.y, board).size();
            return Integer.compare(onward1, onward2);
        });

        // Picks the best moves froms the sorted list
        for (Position nextMove : validMoves) {
            if (solve(nextMove.x, nextMove.y, moveCount + 1, board)) {
                return true;
            }
            // Visually show the knight stepping backward if the path ahead failed
            display.updateBoard(board, x, y);
            try { Thread.sleep(50); } catch (Exception e) {}
        }

        // None of the available moves led to a solution so we Un-mark the board, remove the UI log, and step backward to try a new variation.
        board[x][y] = 0;
        display.removeLog(moveCount);
        return false;
    }
}