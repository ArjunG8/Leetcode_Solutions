class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        combination(candidates,ans,new ArrayList<>(),0,target,0);
        return ans;
    }

    public void combination(int[] arr,List<List<Integer>> ans,List<Integer> temp,int sum,int target,int i){
        if(sum==target){
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(i == arr.length || sum > target){
            return;
        }
                temp.add(arr[i]);
                sum+=arr[i];  
                combination(arr,ans,temp,sum,target,i);
                temp.remove(temp.size()-1);
                combination(arr,ans,temp,sum-arr[i],target,i+1);
    }
}