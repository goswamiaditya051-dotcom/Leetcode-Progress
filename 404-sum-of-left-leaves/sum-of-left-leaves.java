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
    public int sumOfLeftLeaves(TreeNode root) {
        int n = level(root);
        int []arr = new int[n];
        int sum = 0;
        dfs(root,arr,0);
        for(int i = 0; i<arr.length; i++)
        {
            sum = sum + arr[i];
        }
        return sum;
    }
    public void dfs(TreeNode root,int[]arr,int level){
        if(root==null) return;
        if(root.left!=null && root.left.right==null && root.left.left==null ) arr[level] += root.left.val;
        dfs(root.right,arr,level+1);
        dfs(root.left,arr,level+1);
    }
    public int level(TreeNode root){
        if(root==null) return 0;
        int leftlevel = level(root.left);
        int rightlevel = level(root.right);
        return 1 + Math.max(leftlevel,rightlevel);
    }
}