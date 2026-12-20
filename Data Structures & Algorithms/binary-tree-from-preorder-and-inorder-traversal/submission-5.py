# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def buildTree(self, preorder: List[int], inorder: List[int]) -> Optional[TreeNode]:

        self.inMap = {num:idx for idx, num in enumerate(inorder)}

        self.idx = 0

        return self.build(preorder, 0, len(preorder) - 1)

    def build(self, preorder, l, r):

        if l > r:
            return None

        rootVal = preorder[self.idx]
        rootIdx = self.inMap[rootVal]

        self.idx += 1

        root = TreeNode(val=rootVal)
        root.left = self.build(preorder, l, rootIdx - 1)
        root.right = self.build(preorder, rootIdx + 1, r)

        return root

        