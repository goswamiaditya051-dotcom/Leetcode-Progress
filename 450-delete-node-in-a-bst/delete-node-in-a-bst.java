class Solution {
    public TreeNode deleteNode(TreeNode root, int value) {
        if(root==null) return null;
        if(root.val < value )
        {
            root.right = deleteNode(root.right,value);
        }
        else if(root.val > value){
            root.left = deleteNode(root.left,value);
        }
        else{
            // Case 1 LeafNode
            if(root.left==null && root.right==null)
            {
                return null;
            }
            // Case 2 (1 children )
            if(root.left==null)
            {
                return root.right;
            }
            if(root.right==null)
            {
                return root.left;
            }
            // Case 3 (2 Children )
            else{
                TreeNode pred = root.left;
                // Find predecesor
                while(pred.right!=null)
                {
                    pred = pred.right;
                }
                root.left = deleteNode(root.left,pred.val);
                pred.left = root.left;
                pred.right = root.right;
                return pred;
            }
        }
        return root;
    }
}