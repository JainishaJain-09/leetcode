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
    TreeNode ans;
    int maxDepth=0;
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        ans=null;
        maxDepth=0;
        height(root,0);
        return ans;
    }
    public int height(TreeNode root,int depth) {
        if(root==null) return depth;
        int left=height(root.left,depth+1);
        int right=height(root.right,depth+1);
        if(left==right && left>=maxDepth) {
            maxDepth=left;
            ans=root;
        }
        return Math.max(left,right);
    }
}