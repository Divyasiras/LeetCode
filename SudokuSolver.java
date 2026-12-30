class Solution {

    public void solveSudoku(char[][] board) {
        solve(board);
    }

    // Function to solve Sudoku using Backtracking
    public boolean solve(char[][] board) {

        // Step 1: Traverse the Sudoku board
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                // Step 2: Find an empty cell
                if (board[i][j] == '.') {

                    // Step 3: Try digits from 1 to 9
                    for (char ch = '1'; ch <= '9'; ch++) {

                        // Step 4: Check whether the digit is valid
                        if (isValid(board, i, j, ch)) {

                            // Step 5: Place the digit
                            board[i][j] = ch;

                            // Step 6: Recursively solve the board
                            if (solve(board)) {
                                return true;
                            }

                            // Step 7: Backtrack if the choice is incorrect
                            board[i][j] = '.';
                        }
                    }

                    // No valid digit found
                    return false;
                }
            }
        }

        // Step 8: Sudoku is completely solved
        return true;
    }

    // Function to check whether a digit can be placed
    public boolean isValid(char[][] board, int row, int col, char ch) {

        for (int i = 0; i < 9; i++) {

            // Check the row
            if (board[row][i] == ch) {
                return false;
            }

            // Check the column
            if (board[i][col] == ch) {
                return false;
            }

            // Check the 3x3 sub-box
            int boxRow = 3 * (row / 3) + i / 3;
            int boxCol = 3 * (col / 3) + i % 3;

            if (board[boxRow][boxCol] == ch) {
                return false;
            }
        }

        return true;
    }
}
