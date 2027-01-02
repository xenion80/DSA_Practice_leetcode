class Solution {
    public int secondHighest(String s) {
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s!=null || !s.isEmpty()){
                if (Character.isDigit(s.charAt(i))){
                    arr.add(s.charAt(i)-'0');
                }
            }
        }
        int l=-1,sl=-1;
        for(int j=0;j<arr.size();j++){
            if(arr.get(j)>l){
                l=arr.get(j);
            }

        }
        for(int k=0;k<arr.size();k++){
            if(arr.get(k)>sl && arr.get(k)!=l){
                sl=arr.get(k);
            }
        }
        return sl;
        
    }
}