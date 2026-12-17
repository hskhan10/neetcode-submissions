class Solution {

    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (explore(board, i, j, 0, word)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean explore(char[][] board, int x, int y, int index, String word) {
        // BASE CONDITION
        // If all string matched and at end, return true
        if (index == word.length()) {
            return true;
        }
        
        if (!isValidIndex(board, x, y)) {
            return false;
        }

        // if target char not found, break early
        Character target = word.charAt(index);
        if (board[x][y] != target) {
            return false;
        }

        // Else if match found, 
        // mark visited
        char curChar = board[x][y];
        board[x][y] = '#';

        // recursively find neighbors in neighbors and UNVISIT once done.
        boolean foundWord = false;
        if (explore(board, x + 1, y, index + 1, word)
        || explore(board, x - 1, y, index + 1, word)
        || explore(board, x, y + 1, index + 1, word)
        || explore(board, x, y - 1, index + 1, word)) {
            foundWord = true;
        }
        board[x][y] = curChar;
        return foundWord;
    }

    public boolean isValidIndex(char[][] board, int x, int y) {
        if (x < 0 || y < 0) {
            return false;
        }
        if (x >= board.length || y >= board[0].length) {
            return false;
        }

        return true;
    }
}
