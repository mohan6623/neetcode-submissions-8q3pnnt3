class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<String, Set<Character>> squres = new HashMap<>();
        int n = board.length;
        for(int r = 0; r < n; r++){
            for(int c = 0; c < n; c++){
                char ch = board[r][c];
                if(ch == '.'){
                    continue;
                }
                 
                String squre = (r/3) + "," + (c/3);
                if(rows.computeIfAbsent(r, k -> new HashSet<>()).contains(ch)
                || cols.computeIfAbsent(c, k -> new HashSet<>()).contains(ch)
                || squres.computeIfAbsent(squre ,k -> new HashSet<>()).contains(ch)){
                    return false;
                }
                rows.get(r).add(ch);
                cols.get(c).add(ch);
                squres.get(squre).add(ch);
            }
        }
        return true;
    }
}
