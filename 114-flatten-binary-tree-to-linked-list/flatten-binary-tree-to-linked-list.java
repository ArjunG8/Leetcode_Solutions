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
    public void flatten(TreeNode root) {
        if(root==null){
            return;
        }
        TreeNode curr=root;
        while(curr!=null){
            if(curr.left!=null){
            TreeNode node=curr.left;
            while(node.right!=null){
                node=node.right;
            }
            node.right=curr.right;
            curr.right=curr.left;
            curr.left=null;
            }
            curr=curr.right;
        }    
    }
}    
    

    // List<TreeNode> list=new ArrayList<>();
    //     preorder(root,list);
    //     for(int i=0;i<list.size()-1;i++){
    //         list.get(i).left=null;
    //         list.get(i).right=list.get(i+1);
    //     }

    //     if (!list.isEmpty()) {
    //         TreeNode last = list.get(list.size() - 1);
    //         last.left = null;
    //         last.right = null;
    //     }
    
    // public void preorder(TreeNode root, List<TreeNode> list) {
    //     if (root == null) return;
    //     list.add(root);
    //     preorder(root.left, list);
    //     preorder(root.right, list);
    // }
    