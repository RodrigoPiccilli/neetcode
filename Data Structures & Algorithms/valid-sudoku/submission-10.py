class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:

        seen = set()

        for r in range(len(board)):
            for c in range(len(board[r])):
                
                val = board[r][c]

                if val == ".":
                    continue

                rk = str(val) + "seen at row" + str(r)
                ck = str(val) + "seen at col" + str(c)
                sk = str(val) + "seen at square" + str(r // 3) + ", " + str(c // 3)
                if rk in seen or ck in seen or sk in seen:
                    return False

                seen.add(rk)
                seen.add(ck)
                seen.add(sk)

        return True

        