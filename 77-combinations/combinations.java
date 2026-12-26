class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        solve(n,k,ans,new ArrayList<>(),1);
        return ans;
    }

    public void solve(int n,int k,List<List<Integer>> ans,List<Integer> temp,int index){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i=index;i<=n;i++){
            if(temp.size()<k){
                temp.add(i);
                solve(n,k,ans,temp,i+1);
            }
            temp.remove(temp.size()-1);
            // solve(n,k,ans,temp,i);
        }
    }
}