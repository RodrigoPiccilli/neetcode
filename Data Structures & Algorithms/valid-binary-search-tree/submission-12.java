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
    public boolean isValidBST(TreeNode root) {
        return search(root, Integer.MIN_VALUE, Integer.MAX_VALUE); 
    }

    private boolean search(TreeNode node, int l, int r) {

        if(node == null) {
            return true;
        }

        return l < node.val && node.val < r && search(node.left, l, node.val) && search(node.right, node.val, r);


    }
}
