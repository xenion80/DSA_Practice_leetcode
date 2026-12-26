class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> freq=new HashMap<>();
        for(int a:bulbs){
            freq.put(a,freq.getOrDefault(a,0)+1);
        }
        List<Integer> bulb=new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if(entry.getValue()%2!=0){
                bulb.add(entry.getKey());
            }
        }
        Collections.sort(bulb);
        return bulb;

        
    }
}