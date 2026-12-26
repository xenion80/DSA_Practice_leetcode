class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new HashSet<>();
        for(int bulb: bulbs){
            if(!on.add(bulb)){
                on.remove(bulb);
            }
        }
        List<Integer> arr=new ArrayList<>(on);
        Collections.sort(arr);
        return arr;
        
    }
}