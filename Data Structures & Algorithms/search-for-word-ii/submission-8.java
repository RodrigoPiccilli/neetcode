class Solution {

    class TrieNode {

        private TrieNode[] nodes;
        private boolean isCompleteWord;

        public TrieNode() {
            this.nodes = new TrieNode[26];
            this.isCompleteWord = false;
        }

        public void addWord(String word) {

            TrieNode cur = this;

            for(char c : word.toCharArray()) {

                int idx = c - 'a';

                if(cur.nodes[idx] == null) {
                    cur.nodes[idx] = new TrieNode();
                }

                cur = cur.nodes[idx];

            }

            cur.isCompleteWord = true;

        }

    }


    public List<String> findWords(char[][] board, String[] words) {

        Set<String> res = new HashSet<>();

        TrieNode root = new TrieNode();

        for(String word : words) {
            root.addWord(word);
        }

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                search(board, i, j, "", res, root);
            }
        }

        return new ArrayList<>(res);

    }

    private void search(char[][] board, int r, int c, String word, Set<String> res, TrieNode root) {

        if(r < 0 || c < 0 || r >= board.length || c >= board[0].length || board[r][c] == '.' || root.nodes[board[r][c] - 'a'] == null) {
            return;
        }

        char ch = board[r][c];
        board[r][c] = '.';
        word += ch;
        root = root.nodes[ch - 'a'];

        if(root.isCompleteWord) {
            res.add(word);
        }

        search(board, r - 1, c, word, res, root);
        search(board, r + 1, c, word, res, root);
        search(board, r, c - 1, word, res, root);
        search(board, r, c + 1, word, res, root);

        board[r][c] = ch;

    }
}
