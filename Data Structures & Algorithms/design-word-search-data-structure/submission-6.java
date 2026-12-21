class WordDictionary {

    class TrieNode {

        private TrieNode[] nodes;
        private boolean isCompleteWord;

        public TrieNode() {
            this.nodes = new TrieNode[26];
            this.isCompleteWord = false;
        }

    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {

        TrieNode cur = root;

        for(char c : word.toCharArray()) {

            int idx = c - 'a';

            if(cur.nodes[idx] == null) {
                cur.nodes[idx] = new TrieNode();
            }

            cur = cur.nodes[idx];

        }

        cur.isCompleteWord = true;

    }

    public boolean search(String word) {

        TrieNode cur = root;

        for(int i = 0; i < word.length(); i++) {

            char c = word.charAt(i);
            int idx = c - 'a';

            if(c != '.') {
                
                if(cur.nodes[idx] == null) {
                    return false;
                }

                cur = cur.nodes[idx];

            } else {
                
                for(int j = 0; j < cur.nodes.length; j++) {
                    
                    TrieNode replacement = cur.nodes[j];

                    if(searchFromNode(replacement, word.substring(i + 1))) {
                        return true;
                    }

                }

                return false;

            }

        }

        return cur.isCompleteWord;

    }

    private boolean searchFromNode(TrieNode node, String word) {

        if(node == null) {
            return false;
        }

        TrieNode cur = node;

        for(int i = 0; i < word.length(); i++) {

            char c = word.charAt(i);
            int idx = c - 'a';

            if(c != '.') {
                
                if(cur.nodes[idx] == null) {
                    return false;
                }

                cur = cur.nodes[idx];

            } else {

                for(int j = 0; j < cur.nodes.length; j++) {
                    
                    TrieNode replacement = cur.nodes[j];

                    if(searchFromNode(replacement, word.substring(i + 1))) {
                        return true;
                    }

                }

                return false;
            }

        }

        return cur.isCompleteWord;

    }
}
