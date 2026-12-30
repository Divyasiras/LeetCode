import java.util.HashSet;

class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Check rows, columns and 3x3 boxes
        for (int i = 0; i < 9; i++) {

            HashSet<Character> row = new HashSet<>();
            HashSet<Character> col = new HashSet<>();
            HashSet<Character> box = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                // Check rows
                if (board[i][j] != '.') {
                    if (!row.add(board[i][j])) {
                        return false;
                    }
                }

                // Check columns
                if (board[j][i] != '.') {
                    if (!col.add(board[j][i])) {
                        return false;
                    }
                }

                // Check 3x3 boxes
                int r = 3 * (i / 3) + j / 3;
                int c = 3 * (i % 3) + j % 3;

                if (board[r][c] != '.') {
                    if (!box.add(board[r][c])) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
