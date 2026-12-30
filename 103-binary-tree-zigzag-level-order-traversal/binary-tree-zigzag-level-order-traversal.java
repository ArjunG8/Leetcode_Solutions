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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(root, 0, ans,0);
        return ans;
    }
    
    public void solve(TreeNode root, int level, List<List<Integer>> ans,int indicator) {
        if (root == null) return;

        if (ans.size() == level) {
            ans.add(new ArrayList<>());
        }
        if(indicator==0){
            ans.get(level).add(root.val);
        }else{
            ans.get(level).add(0,root.val);
        }
        if(indicator==0){
            solve(root.left, level + 1, ans,1);
            solve(root.right, level + 1, ans,1);
        }else{
            solve(root.left, level + 1, ans,0);
            solve(root.right, level + 1, ans,0);
        }
        
    }
}