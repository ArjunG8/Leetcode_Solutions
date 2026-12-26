class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        validPartition(s,0,ans,new ArrayList<>());
        return ans;
    }

    public void validPartition(String s,int index,List<List<String>> ans,List<String> temp){
        if(index==s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i=index;i<s.length();i++){
            String sub=s.substring(index,i+1);
            if(ispalindrome(sub)){
                temp.add(sub);
                validPartition(s,i+1,ans,temp);
                temp.remove(temp.size()-1);
            }
        }
    }

    public boolean ispalindrome(String s){
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}