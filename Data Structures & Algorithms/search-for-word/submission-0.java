class Solution {
    public boolean exist(char[][] board, String word) {
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                if (explore(board, x, y, 0, word)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    public boolean explore(char[][] board, int x, int y, int wordIndex, String word) {
        // Base condition
        // If at terminal char, return true. Only got here with prior success
        if (wordIndex == word.length()) {
            return true;
        }
        
        if (!isValidIndex(board, x, y)) {
            return false;
        }

        // If mismatch, fail early
        char curChar = board[x][y];
        if (curChar != word.charAt(wordIndex)) {
            return false;
        }

        // If already visited, return false
        if (curChar == '#') {
            return false;
        }

        // Match success, mark current as visited via overwrite
        board[x][y] = '#';

        // Visit any neighbor has match
        if (explore(board, x + 1, y, wordIndex + 1, word) ||
            explore(board, x - 1, y, wordIndex + 1, word) ||
            explore(board, x, y + 1, wordIndex + 1, word) ||
            explore(board, x, y - 1, wordIndex + 1, word)
        ) {
            return true;
        }

        // Unmark visited before returning
        board[x][y] = curChar;
        return false;
    }

    public boolean isValidIndex(char[][] board, int x, int y) {
        if (x < 0 || y < 0 || board.length == 0) { 
            return false;
        }
        if (x >= board.length || y >= board[0].length) {
            return false;
        }

        return true;
    }




}
