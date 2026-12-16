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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        boolean[] res = new boolean[] {false};

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);

        while(!q.isEmpty()) {

            int size = q.size();

            for(int i = 0; i < size; i++) {
                TreeNode r = q.poll();
                
                sameTree(r, subRoot, res);

                if(res[0]) {
                    return true;
                }

                if(r == null) {
                    continue;
                }

                q.offer(r.left);
                q.offer(r.right);

            }

        }

        return false;

    }

    private void sameTree(TreeNode root, TreeNode subRoot, boolean[] res) {

        Queue<TreeNode> q1 = new LinkedList<>();
        Queue<TreeNode> q2 = new LinkedList<>();

        q1.offer(root);
        q2.offer(subRoot);

        while(!q1.isEmpty() && !q2.isEmpty()) {

            if(q1.size() != q2.size()) {
                return;
            }

            int size = q1.size();

            for(int i = 0; i < size; i++) {

                TreeNode n1 = q1.poll();
                TreeNode n2 = q2.poll();

                if(n1 == null && n2 == null) {
                    continue;
                }

                if(n1 == null || n2 == null || n1.val != n2.val) {
                    return;
                }


                q1.offer(n1.left);
                q1.offer(n1.right);
                q2.offer(n2.left);
                q2.offer(n2.right);

            }

        }

        res[0] = true;

    }
}
