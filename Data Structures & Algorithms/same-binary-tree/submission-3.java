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
    public boolean isSameTree(TreeNode p, TreeNode q) {

        if(p == null && q == null) {
            return true;
        }

        if((p == null && q != null) || (p != null && q == null)) {
            return false;
        }

        Queue<TreeNode> q1 = new LinkedList<>();
        Queue<TreeNode> q2 = new LinkedList<>();

        q1.offer(p);
        q2.offer(q);

        while(!q1.isEmpty() && !q2.isEmpty()) {

            if(q1.size() != q2.size()) {
                return false;
            }

            int size = q1.size();

            for(int i = 0; i < size; i++) {

                TreeNode n1 = q1.poll();
                TreeNode n2 = q2.poll();

                if(n1.val != n2.val) {
                    return false;
                }

                if((n1.left == null && n2.left != null) || (n1.left != null && n2.left == null)) {
                    return false;
                }

                if(n1.left != null) {
                    q1.offer(n1.left);
                }

                if(n1.right != null) {
                    q1.offer(n1.right);
                }

                if(n2.left != null) {
                    q2.offer(n2.left);
                }

                if(n2.right != null) {
                    q2.offer(n2.right);
                }


            }


        }

        return q1.size() == q2.size();



        
    }
}
