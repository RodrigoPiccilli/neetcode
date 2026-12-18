/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    // KEY = Node Val, VAL = Index
    Map<Integer, Integer> map = new HashMap<>();

    int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return rebuildTree(preorder, 0, inorder.length - 1);        
    }

    private TreeNode rebuildTree(int[] preorder, int l, int r) {

        if(l > r) {
            return null;
        }

        int rootVal = preorder[idx++];
        int rootIdx = map.get(rootVal);

        TreeNode root = new TreeNode(rootVal);
        root.left = rebuildTree(preorder, l, rootIdx - 1);
        root.right = rebuildTree(preorder, rootIdx + 1, r);

        return root;


    }
}
