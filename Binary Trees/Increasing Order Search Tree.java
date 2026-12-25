//LeetCode 897 – Increasing Order Search Tree
/*Approach: Inorder Traversal
A Binary Search Tree's inorder traversal visits nodes in ascending order.

We need to rearrange the tree so that:
- Every node has no left child.
- Every node except the last has only a right child.
- Values appear in increasing order.
Steps:
1. Perform inorder traversal (Left → Root → Right).
2. Create a new tree using the visited nodes.
3. Connect each node to the previous node's right pointer.
4. Keep all left pointers null.
- Time Complexity: \(O(n)\) — Every node is visited once.
- Space Complexity: \(O(h)\) — Recursion stack, where \(h\) is the tree height.
*/
class Solution {
    
    TreeNode dummy = new TreeNode(0);
    TreeNode curr = dummy;

    public TreeNode increasingBST(TreeNode root) {
        inorder(root);
        return dummy.right;
    }

    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);

        root.left = null;
        curr.right = root;
        curr = root;

        inorder(root.right);
    }
}
