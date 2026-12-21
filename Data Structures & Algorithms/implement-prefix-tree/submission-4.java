class PrefixTree {


    class Node {

        private boolean isCompleteWord;
        private Node[] nodes;

        public Node() {
            this.isCompleteWord = false;
            this.nodes = new Node[26];
        }

    }

    private Node root;

    public PrefixTree() {
        this.root = new Node();
    }

    public void insert(String word) {

        Node traverse = root;

        for(int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';

            if(traverse.nodes[idx] == null) {
                traverse.nodes[idx] = new Node();
            }

            traverse = traverse.nodes[idx];

        }

        traverse.isCompleteWord = true;

    }

    public boolean search(String word) {

        Node traverse = root;

        for(int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';

            if(traverse.nodes[idx] == null) {
                return false;
            }

            traverse = traverse.nodes[idx];

        }

        return traverse.isCompleteWord;

    }

    public boolean startsWith(String prefix) {

        Node traverse = root;

        for(int i = 0; i < prefix.length(); i++) {

            int idx = prefix.charAt(i) - 'a';

            if(traverse.nodes[idx] == null) {
                return false;
            }

            traverse = traverse.nodes[idx];

        }

        return true;

    }
}
