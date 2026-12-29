# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def buildTree(self, preorder: List[int], inorder: List[int]) -> Optional[TreeNode]:

        idxMap = {val:idx for idx, val in enumerate(inorder)}

        self.idx = 0

        def build(l, r):

            if l > r:
                return

            nodeVal = preorder[self.idx]
            nodeIdx = idxMap[nodeVal]
            self.idx += 1

            node = TreeNode(val=nodeVal)

            node.left = build(l, nodeIdx - 1)
            node.right = build(nodeIdx + 1, r)

            return node

        return build(0, len(preorder) - 1)
