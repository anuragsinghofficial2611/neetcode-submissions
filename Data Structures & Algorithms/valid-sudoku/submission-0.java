class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                // checking row
                HashSet<Character> set = new HashSet<>();
                for (int k = 0; k < board.length; k++) {
                    if (board[k][j] != '.') {
                        if (!set.contains(board[k][j]))
                            set.add(board[k][j]);
                        else
                            return false;
                    }
                }
                set.clear();
                // checking column
                for (int k = 0; k < board[i].length; k++) {
                    if (board[i][k] != '.') {
                        if (!set.contains(board[i][k]))
                            set.add(board[i][k]);
                        else
                            return false;
                    }
                }
            }
        }
        for (int i = 0; i < board.length; i += 3) {
            for (int j = 0; j < board.length; j += 3) {
                HashSet<Character> set = new HashSet<>();
                for (int k = i; k < i + 3; k++) {
                    for (int l = j; l < j + 3; l++) {
                        if (board[k][l] != '.') {
                            if (!set.contains(board[k][l]))
                                set.add(board[k][l]);
                            else
                                return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
