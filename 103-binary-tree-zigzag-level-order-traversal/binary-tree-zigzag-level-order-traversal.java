class Solution {
    class Pair{
        int level;
        TreeNode node;

        Pair(int level,TreeNode node){
            this.level = level;
            this.node = node;
        }
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
        List<List<Integer>> list = new ArrayList<>();
        int n = levels(root);

        for(int i = 0; i<n; i++)
        {
            list.add(new ArrayList<>());
        }
        Queue<Pair> q = new LinkedList<>();
        if(root!=null) q.add(new Pair(0,root));

        while(q.size() > 0 )
        {
            Pair front = q.remove();
            int level = front.level;
            TreeNode node = front.node;
            list.get(level).add(node.val);
            if(node.left!=null) q.add(new Pair(level+1,node.left));
            if(node.right!=null) q.add(new Pair(level+1,node.right));
        } 

        for(int i = 0; i<list.size(); i++)
        {
            if(i%2!=0) Collections.reverse(list.get(i));
        }

        return list;


    }
    public int levels(TreeNode root){
        if(root==null) return 0;
        int leftlevel = levels(root.left);
        int rightlevel = levels(root.right);
        return 1 + Math.max(leftlevel,rightlevel);
    }
}