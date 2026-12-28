class Solution {

    class TrieNode {

        private TrieNode[] children;
        private boolean isCompleteWord;

        public TrieNode() {
            this.children = new TrieNode[26];
            this.isCompleteWord = false;
        }

        public void addWord(String word) {

            TrieNode cur = this;

            for(char c : word.toCharArray()) {
                
                int idx = c - 'a';

                if(cur.children[idx] == null) {
                    cur.children[idx] = new TrieNode();
                }

                cur = cur.children[idx];
            }

            cur.isCompleteWord = true;

        }
        

    }

    public List<String> findWords(char[][] board, String[] words) {

        TrieNode root = new TrieNode();

        for(String word : words) {
            root.addWord(word);
        }

        Set<String> res = new HashSet<>();

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                findWord(root, board, i, j, "", res);
            }
        }


        return new ArrayList<String>(res);
        
    }

    private void findWord(TrieNode cur, char[][] board, int r, int c, String word, Set<String> res) {

        if(r < 0 || c < 0 || r >= board.length || c >= board[0].length || board[r][c] == '.' || cur.children[board[r][c] - 'a'] == null) {
            return;
        }

        char ch = board[r][c];
        board[r][c] = '.';
        word += ch;
        cur = cur.children[ch - 'a'];

        if(cur.isCompleteWord) {
            res.add(word);
        }

        findWord(cur, board, r - 1, c, word, res);
        findWord(cur, board, r + 1, c, word, res);
        findWord(cur, board, r, c - 1, word, res);
        findWord(cur, board, r, c + 1, word, res);

        board[r][c] = ch;

    }
}
