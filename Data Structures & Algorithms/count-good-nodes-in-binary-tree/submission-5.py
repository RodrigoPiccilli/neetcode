# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def goodNodes(self, root: TreeNode) -> int:

        res = []
        self.dfs(root, float('-inf'), res)
        return len(res)

    def dfs(self, root, maxSeen, res):

        if not root:
            return

        if root.val >= maxSeen:
            res.append(root.val)
            
        maxSeen = max(maxSeen, root.val)
        self.dfs(root.left, maxSeen, res)
        self.dfs(root.right, maxSeen, res)

           



        