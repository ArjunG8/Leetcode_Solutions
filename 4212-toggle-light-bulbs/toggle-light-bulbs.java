class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        Map<Integer,Integer> map=new TreeMap<>();
        for(int bulb:bulbs){
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()%2==1){
                list.add(entry.getKey());
            }
        }
        return list;
    }
}