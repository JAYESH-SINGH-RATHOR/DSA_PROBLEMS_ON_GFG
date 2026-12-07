class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        int n = arr.length;
        int minele = n / 3;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int e : arr){
            if(!map.containsKey(e)){
                map.put(e , 0);
            }else{
                int freq = map.get(e);
                map.put(e , freq + 1);
            }
        }
        for(int e : map.keySet()){
            if(map.get(e) >= minele){
                res.add(e);
            }
        }
        Collections.sort(res);
        return res;
    }
}