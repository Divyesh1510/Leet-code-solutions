class Solution {
    private boolean[][] rows = new boolean[9][9];
    private boolean[][] cols = new boolean[9][9];
    private boolean[][] boxes = new boolean[9][9];

    public void solveSudoku(char[][] board) {
        // Pre-populate tracking arrays with existing numbers
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int num = board[r][c] - '1';
                    int boxIndex = (r / 3) * 3 + (c / 3);
                    rows[r][num] = true;
                    cols[c][num] = true;
                    boxes[boxIndex][num] = true;
                }
            }
        }

        backtrack(board, 0, 0);
    }

    private boolean backtrack(char[][] board, int r, int c) {
        if (r == 9) {
            return true; // Solved all rows
        }

        int nextRow = (c == 8) ? r + 1 : r;
        int nextCol = (c == 8) ? 0 : c + 1;

        if (board[r][c] != '.') {
            return backtrack(board, nextRow, nextCol);
        }

        int boxIndex = (r / 3) * 3 + (c / 3);
        for (int num = 0; num < 9; num++) {
            if (!rows[r][num] && !cols[c][num] && !boxes[boxIndex][num]) {
                // Place digit
                board[r][c] = (char) (num + '1');
                rows[r][num] = true;
                cols[c][num] = true;
                boxes[boxIndex][num] = true;

                if (backtrack(board, nextRow, nextCol)) {
                    return true;
                }

                // Backtrack
                board[r][c] = '.';
                rows[r][num] = false;
                cols[c][num] = false;
                boxes[boxIndex][num] = false;
            }
        }

        return false;
    }
}