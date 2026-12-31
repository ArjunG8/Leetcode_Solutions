class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        Set<Integer> set=new HashSet<>();
        set.add(edges[0][0]);
        set.add(edges[0][1]);
        int ans=0; 
        for(int[] arr:edges){
            if(set.contains(arr[0])){
                ans=arr[0];
            }
            if(set.contains(arr[1])){
                ans=arr[1];
            }
            }
        return ans;//
    }
}