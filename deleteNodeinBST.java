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
    public TreeNode deleteNode(TreeNode root, int key) {
        List<TreeNode> l = new ArrayList<>();
        inorder(root, l);

        for (int i = 0; i < l.size(); i++) {
            if (l.get(i).val == key) {
                l.remove(i);
                break;
            }
        }

        return build(l, 0, l.size() - 1);
    }

    public void inorder(TreeNode root, List<TreeNode> list) {
        if (root == null) {
            return;
        }
        inorder(root.left, list);    
        list.add(root);
        inorder(root.right, list);  
    }

    public TreeNode build(List<TreeNode> list, int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        int mid = lo + (hi - lo) / 2;
        TreeNode node = list.get(mid);
        node.left = build(list, lo, mid - 1);    
        node.right = build(list, mid + 1, hi);
        return node;
    }
}
