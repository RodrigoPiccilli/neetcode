# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def buildTree(self, preorder: List[int], inorder: List[int]) -> Optional[TreeNode]:
        
        indices = {num:idx for idx, num in enumerate(inorder)}

        self.idx = 0

        def build(preorder, l, r):

            if l > r:
                return

            rootVal = preorder[self.idx]
            rootIdx = indices[rootVal]
            self.idx += 1

            root = TreeNode(val=rootVal)
            root.left = build(preorder, l, rootIdx - 1)
            root.right = build(preorder, rootIdx + 1, r)

            return root

        return build(preorder, 0, len(inorder) - 1)