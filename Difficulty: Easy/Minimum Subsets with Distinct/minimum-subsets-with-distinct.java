class Solution {
    public int minSubsets(int[] arr) {
        // code here
        Map<Integer , Integer> map = new HashMap<>();
        for(int e : arr){
            if(!map.containsKey(e)){
                map.put(e , 1);
            }else{
                int freq = map.get(e);
                map.put(e , freq + 1);
            }
        }
        int maxfreq = 1;
        for(int e : map.values()){
            maxfreq = Math.max(e , maxfreq);
        }
        return maxfreq;
    }
}