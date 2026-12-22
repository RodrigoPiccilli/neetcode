class Solution:

    class TrieNode:

        def __init__(self):
            self.nodes = [None] * 26
            self.isCompleteWord = False
        
        def addWord(self, word):
            
            cur = self

            for c in word:

                idx = ord(c) - ord('a')
                if not cur.nodes[idx]:
                    cur.nodes[idx] = Solution.TrieNode()

                cur = cur.nodes[idx]

            cur.isCompleteWord = True


    def findWords(self, board: List[List[str]], words: List[str]) -> List[str]:

        self.root = Solution.TrieNode()

        res = set()

        for word in words:
            self.root.addWord(word)

        def search(node, r, c, word):

            if (r < 0 or 
                r >= len(board) or 
                c < 0 or 
                c >= len(board[0]) or 
                board[r][c] == '.' or
                not node.nodes[ord(board[r][c]) - ord('a')]):
                return

            ch = board[r][c]
            board[r][c] = '.'

            node = node.nodes[ord(ch) - ord('a')]
            word += ch

            search(node, r - 1, c, word)
            search(node, r + 1, c, word)
            search(node, r, c - 1, word)
            search(node, r, c + 1, word)

            board[r][c] = ch

            if node.isCompleteWord:
                res.add(word)



        for i in range(len(board)):
            for j in range(len(board[i])):
                search(self.root, i, j, "")

        return list(res)

        