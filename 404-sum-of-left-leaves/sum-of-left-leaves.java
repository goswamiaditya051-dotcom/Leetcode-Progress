class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        
        int n = levels(root);
        int[]arr = new int[n];
        dfs(root,0,arr);

        int sum = 0;

        for(int i = 0; i<arr.length; i++)
        {
            sum = sum + arr[i];
        }

        return sum;

    }
    public int levels(TreeNode root){
        if(root==null) return 0;
        int leftlevel = levels(root.left);
        int rightlevel = levels(root.right);
        return 1 + Math.max(leftlevel,rightlevel);
    }
    public void dfs(TreeNode root,int level,int[]arr){
        if(root==null) return;
        if(root.left!=null && root.left.left==null && root.left.right==null )
        {
            arr[level] += root.left.val;  
        }
        dfs(root.right,level+1,arr);
        dfs(root.left,level+1,arr);
    }
}