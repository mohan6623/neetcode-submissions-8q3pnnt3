class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        Map<Integer, List<Character>> rows = new HashMap<>();
        Map<Integer, List<Character>> cols = new HashMap<>();
        Map<String, List<Character>> squares = new HashMap<>();

        for(int row = 0; row < n; row++){
            for(int col = 0; col < n; col++){
                char ch = board[row][col];
                String square = (row/3) + "," + (col/3);
                if(ch == '.') continue;
                if(rows.computeIfAbsent(row, k -> new ArrayList<>()).contains(ch) 
                || cols.computeIfAbsent(col, k -> new ArrayList<>()).contains(ch) 
                || squares.computeIfAbsent(square, k -> new ArrayList<>()).contains(ch)){
                    return false;
                }
                rows.get(row).add(ch);
                cols.get(col).add(ch);
                squares.get(square).add(ch);
            }
        }
        return true;
    }
}
