// class Solution {
//     public int findUnique(int[] arr) {
//         // code here
//         int n = arr.length;
//         int max = 0;
//         for(int e : arr){
//             if(e > max){
//                 max = Math.max(max , e);
//             }
//         }
//         int freq[] = new int[max + 1];
//         for(int e : arr){
//             freq[e]++;
//         }
//         for(int e : arr){
//             if(freq[e] == 1){
//                 return e;
//             }
//         }
//         return -1;
//     }
// }

class Solution {
    public int findUnique(int[] arr) {
    Map<Integer , Integer> map = new HashMap<>();
    for(int e : arr){
        if(!map.containsKey(e)){
        map.put(e , 1);
        }else{
            int freq = map.get(e);
            map.put(e , freq + 1);
        }
    }
    for(int e : arr){
        if(map.get(e) == 1){
            return e;
        }
    }
    return -1;
    }
}