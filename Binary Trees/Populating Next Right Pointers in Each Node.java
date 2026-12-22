//LeetCode 116 – Populating Next Right Pointers in Each Node
/*Approach: BFS (Level Order Traversal)
We need to connect each node to its immediate right node at the same level.
1. Use a queue to traverse the tree level by level.
2. Store the current level's size.
3. Process all nodes at that level.
4. Connect each node to the next node in the queue.
5. The last node of each level points to null.
- Time Complexity: \(O(n)\) — Every node is visited once.
- Space Complexity: \(O(n)\) — Queue can store up to one level of nodes.
*/
class Solution {
    public Node connect(Node root) {
        if (root == null) {
            return null;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                Node curr = queue.poll();

                if (i < size - 1) {
                    curr.next = queue.peek();
                }

                if (curr.left != null) {
                    queue.offer(curr.left);
                }

                if (curr.right != null) {
                    queue.offer(curr.right);
                }
            }
        }

        return root;
    }
}
