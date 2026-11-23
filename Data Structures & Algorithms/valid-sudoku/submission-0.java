class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<Character> set = new HashSet<>();

        // Check rows
        for (int i = 0; i < board.length; i++) {
            if (!checkRow(board, set, i)) {
                return false;
            }
        }

        // Check columns
        for (int i = 0; i < board[0].length; i++) {
            if (!checkColumn(board, set, i)) {
                return false;
            }
        }

        // Check 3x3 grids
        for (int i = 0; i < board.length; i += 3) {
            for (int j = 0; j < board[0].length; j += 3) {
                if (!checkGrid(board, set, i, j)) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean checkRow(
        char[][] board,
        HashSet<Character> set,
        int row
    ) {
        for (int i = 0; i < 9; i++) {

            char current = board[row][i];

            if (current == '.') continue;

            if (set.contains(current)) {
                set.clear();
                return false;
            }

            set.add(current);
        }

        set.clear();
        return true;
    }

    public static boolean checkColumn(
        char[][] board,
        HashSet<Character> set,
        int column
    ) {
        for (int i = 0; i < 9; i++) {

            char current = board[i][column];

            if (current == '.') continue;

            if (set.contains(current)) {
                set.clear();
                return false;
            }

            set.add(current);
        }

        set.clear();
        return true;
    }

    public static boolean checkGrid(
        char[][] board,
        HashSet<Character> set,
        int startX,
        int startY
    ) {
        for (int i = startX; i < startX + 3; i++) {
            for (int j = startY; j < startY + 3; j++) {

                char current = board[i][j];

                if (current == '.') continue;

                if (set.contains(current)) {
                    set.clear();
                    return false;
                }

                set.add(current);
            }
        }

        set.clear();
        return true;
    }

}
