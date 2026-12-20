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
    public boolean isSameTreeRec(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        boolean res = isSameTree(p.left, q.left);
        if (res == false) return false;
        res = isSameTree(p.right, q.right);
        return res;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        ArrayDeque<TreeNode> pueue = new ArrayDeque<>();
        boolean res = true;
        if (q == p) return true;
        else if (q == null || p == null) return false;
        queue.offer(q);
        pueue.offer(p);

        while (!queue.isEmpty()) {
            var qtop = queue.poll();
            var ptop = pueue.poll();

            if (ptop == null || qtop == null) {
                return false;
            }else if (ptop.val != qtop.val) {
                return false;
            }
            if ((qtop.left == null || ptop.left == null) && (ptop.left != qtop.left)) {
                return false;
            }

            if ((qtop.right == null || ptop.right == null) && (ptop.right != qtop.right)) {
                return false;
            }
            
            if (qtop.left != null) queue.offer(qtop.left);
            if (qtop.right != null) queue.offer(qtop.right);

            if (ptop.left != null) pueue.offer(ptop.left);
            if (ptop.right != null) pueue.offer(ptop.right);
        }

        if (!pueue.isEmpty()) res = false;
        return res;

    }
}
