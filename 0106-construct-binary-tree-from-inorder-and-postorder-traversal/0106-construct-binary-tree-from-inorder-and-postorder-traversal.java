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
    HashMap<Integer,Integer> map=new HashMap<>();
    int postIndex;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        postIndex=postorder.length-1;
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return solve(postorder,0,inorder.length-1);
    }
    public TreeNode solve(int[] postorder,int start,int end){
        if(start>end) return null;
        int val=postorder[postIndex--];
        TreeNode root=new TreeNode(val);
        int index=map.get(val);
        root.right=solve(postorder,index+1,end);
        root.left=solve(postorder,start,index-1);
        return root;
    }
}