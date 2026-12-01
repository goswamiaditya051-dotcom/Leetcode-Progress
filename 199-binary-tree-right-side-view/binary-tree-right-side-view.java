
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        int n = level(root);
        int arr[] = new int[n];
        dfs(root,arr,0);
        
        for(int ele : arr)
        {
            list.add(ele);
        }
        return list;

    }
    public void dfs(TreeNode root,int []arr,int level){
        if(root==null) return;
        arr[level] = root.val;
        dfs(root.left,arr,level+1);
        dfs(root.right,arr,level+1);
    }
    public int level(TreeNode root){
        if(root==null ) return 0;
        int leftlevel = level(root.left);
        int rightlevel = level(root.right);
        return 1+Math.max(leftlevel,rightlevel);
    }
}