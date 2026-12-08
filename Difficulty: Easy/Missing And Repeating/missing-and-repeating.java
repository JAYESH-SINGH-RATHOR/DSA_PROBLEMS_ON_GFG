class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {
        // code here
        ArrayList<Integer>res = new ArrayList<>();
        int n = arr.length;
        long expectedSum = (long) n * (n + 1) / 2;
        Map<Integer ,Integer> map = new HashMap<>();
        long sum = 0;
        for(int e : arr){
            sum += e;
            if(!map.containsKey(e)){
                map.put(e , 1);
            }else{
                int freq = map.get(e);
                map.put(e , freq + 1);
            }
        }
        for(int e : map.keySet()){
            if(map.get(e) > 1){
                res.add(e);
                int missing = (int) (e + (expectedSum - sum));
                res.add(missing);
                break;
            }
            
        }
        return res;
    }
}
