class Solution {
    public int pathSum(TreeNode root, int target) {
        if(root==null) return 0;
        int count = 0;
        int sum = 0;
        
        return levels(root,sum,target) + pathSum(root.left,target) + pathSum(root.right,target);
    
    }
    public int levels(TreeNode root,long sum,int target){
        int match = 0;
        if(root==null) return 0;
        sum = sum + root.val;
        if(sum==target)
        {
            match = 1;
        }

        int leftlevel = levels(root.left,sum,target);
        int rightlevel = levels(root.right,sum,target);
        
        return match + leftlevel + rightlevel;
    }
}