class Solution {

    public boolean exist(char[][] board, String word) {
        if (board.length == 0) {
            return false;
        }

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
        // Base case
        if (index == word.length()) {
            return true;
        }

        // Invalid check
        if (!isValidIndex(board, x, y)) {
            return false;
        }

        // Check char
        char targetChar = word.charAt(index);
        // If no match, return early
        if (board[x][y] != targetChar) {
            return false;
        }

        // Char matches
        char tempChar = board[x][y];
        // Mark
        board[x][y] = '#';
        // Recurse
        // Check neighbors for index + 1
        boolean result = explore(board, x + 1, y, index + 1, word) ||
                explore(board, x - 1, y, index + 1, word) ||
                explore(board, x, y + 1, index + 1, word) ||
                explore(board, x, y - 1, index + 1, word);

        // If unsucessful dfs, unmark
        if (result == false) {
            board[x][y] = tempChar;
        }

        return result;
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
