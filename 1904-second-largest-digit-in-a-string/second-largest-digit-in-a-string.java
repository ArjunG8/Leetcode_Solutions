class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set=new TreeSet<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                set.add(s.charAt(i)-'0');
            }
        }
        int i=0;
        for(int num:set){
            if(i==set.size()-2){
                return num;
            }
            i++;
        }
        return -1;
    }
}