import java.util.HashMap;

class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap[] row = new HashMap[9];
        HashMap[] column = new HashMap[9];
        HashMap[] box = new HashMap[9];
        for (int i = 0; i < 9; i++) {
            row[i] = new HashMap(9);
            column[i] = new HashMap(9);
            box[i] = new HashMap(9);
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char digit = board[i][j];
                if (digit == '.') {
                    continue;
                }
                int boxIndex = i / 3 * 3 + j / 3;
                if (row[i].containsKey(digit) || column[j].containsKey(digit)
                        || box[boxIndex].containsKey(digit)) {
                    return false;
                }
                row[i].put(digit, true);
                column[j].put(digit, true);
                box[boxIndex].put(digit, true);
            }
        }

        return true;
    }
}
