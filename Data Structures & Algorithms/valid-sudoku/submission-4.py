class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        rows = defaultdict(set)
        cols = defaultdict(set)
        squares = defaultdict(set)

        for row in range(9):
            for col in range(9):
                ch = board[row][col]
                if ch == ".":
                    continue

                square = f"{row//3},{col//3}"
                if ch in rows[row] or ch in cols[col] or ch in squares[square]:
                    return False
                rows[row].add(ch)
                cols[col].add(ch)
                squares[square].add(ch)
        
        return True

        