class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Set<List<Integer>> ans=new HashSet<>();
        Arrays.sort(candidates);
        combination(candidates,ans,new ArrayList<>(),target,0);
        return new ArrayList<>(ans);
    }

    public void combination(int[] arr,Set<List<Integer>> ans,List<Integer> temp,int target,int i){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(i == arr.length || target<0){
            return;
        }
        for(int j=i;j<arr.length;j++){
            if(j>i&&arr[j]==arr[j-1]) continue;
            if(arr[j]>target) break;
                temp.add(arr[j]);
                combination(arr,ans,temp,target-arr[j],j+1);
                temp.remove(temp.size()-1);
        }        
    }
}