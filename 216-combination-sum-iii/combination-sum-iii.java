class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        solve(k,n,ans,new ArrayList<>(),1);
        return ans;
    }

    public void solve(int k,int n,List<List<Integer>> ans,List<Integer> temp,int index){
        if(n==0&&k==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(k==0||n<0){
            return;
        }
        for(int i=index;i<=9;i++){
            if(i>n){
                break;
            }
            temp.add(i);
            solve(k-1,n-i,ans,temp,i+1);
            int t=temp.remove(temp.size()-1);
        } 
    }
}