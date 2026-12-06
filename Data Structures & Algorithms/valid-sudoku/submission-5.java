class Solution {
    public boolean isValidSudoku(char[][] board) {
        /*
        idea: use 3 lists of hashsets: column, row and 3x3s, if the number appared more than once, 
        then return false
        */

        List<Set<Character>> rows = new ArrayList<>();
        List<Set<Character>> cols = new ArrayList<>();
        List<Set<Character>> squares = new ArrayList<>();

        for (int i= 0; i< 9; i++) {
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            squares.add(new HashSet<>());
        }

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char cur = board[row][col];
                if (cur == '.') continue;
                int squareInd = (row/3) *3 + col/3;
                if (rows.get(row).contains(cur) || 
                cols.get(col).contains(cur) ||
                squares.get(squareInd).contains(cur)) return false;

                rows.get(row).add(cur);
                cols.get(col).add(cur);
                squares.get(squareInd).add(cur);
            }
        }
        return true;
    }
}
