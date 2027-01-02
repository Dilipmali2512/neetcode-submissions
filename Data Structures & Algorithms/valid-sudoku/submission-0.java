class Solution {
     public static boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {

                if (board[i][j] != '.') {
                    // check for row
                    Boolean isRowClear = checkForRow(board, i, j, board[i][j]);

                    // check for col
                    Boolean isColClear = checkForCol(board, i, j, board[i][j]);

                    // check in sub-box
                    Boolean issubBoxClear = checkForSubBox(board, i, j, board[i][j]);

                    if (!isColClear || !isRowClear || !issubBoxClear) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public static boolean checkForRow(char[][] board, int row, int col, char c) {
        for (int i = row + 1; i < board.length; i++) {
            if (board[i][col] == c) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkForCol(char[][] board, int row, int col, char c) {
        for (int i = col + 1; i < board.length; i++) {
            if (board[row][i] == c) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkForSubBox(char[][] board, int row, int col, char c) {

        int rs = (row / 3) * 3;
        int cs = (col / 3) * 3;
        for (int i = rs; i < rs + 3; i++) {
            for (int j = cs; j < cs + 3; j++) {
                if (board[i][j] == c && row != i && col != j) {
                    return false;
                }
            }
        }
        return true;
    }
}
