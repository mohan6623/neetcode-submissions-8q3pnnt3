class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> row = new HashMap<>();
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<String, Set<Character>> squares = new HashMap();

        for(int r = 0; r < 9; r++){
            for(int c = 0; c < 9; c++){
                char value = board[r][c];
                if(value == '.') continue;
                String squareKey = (r/3) + "," + (c/3);
                if(row.computeIfAbsent(r, k -> new HashSet<>()).contains(value) ||
                    col.computeIfAbsent(c, k -> new HashSet<>()).contains(value) ||
                    squares.computeIfAbsent(squareKey, k -> new HashSet<>()).contains(value)){
                        return false;
                    }
                row.get(r).add(value);
                col.get(c).add(value);
                squares.get(squareKey).add(value);
            }
        }
        return true;
    }
}
