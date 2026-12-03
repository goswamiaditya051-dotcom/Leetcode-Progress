class Solution {
     List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        int sum = 0;
        List<Integer> arr = new ArrayList<>();
        dfs(root,sum,targetSum,arr);
        return list;
    }
    public void dfs(TreeNode root,int sum,int target,List<Integer> arr){
        if(root==null) return;
        sum = sum + root.val; 
        arr.add(root.val);
        if(sum==target)
        {
            if(root.left==null && root.right==null )
            list.add(new ArrayList<>(arr));
        }
        dfs(root.left,sum,target,arr);
        dfs(root.right,sum,target,arr);
        arr.remove(arr.size()-1);
        
    }
}