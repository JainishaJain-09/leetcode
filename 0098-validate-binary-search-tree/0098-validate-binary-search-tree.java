class Solution {
    public boolean isValidBST(TreeNode root) {
        return tree(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    public boolean tree(TreeNode root,long min,long max){
        if(root==null) return true;
        if(root.val<=min || root.val>=max) return false;
        return tree(root.left,min,root.val) && tree(root.right,root.val,max);
    }
}