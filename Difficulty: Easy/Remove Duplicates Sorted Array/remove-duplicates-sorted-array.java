// class Solution {
//     ArrayList<Integer> removeDuplicates(int[] arr) {
//         ArrayList<Integer> res = new ArrayList<>();
//         HashMap<Integer, Integer> map = new HashMap<>();

//         for (int e : arr) {
//             if (!map.containsKey(e)) {
//                 res.add(e);
//                 map.put(e, 1);
//             }
//         }
//         return res;
//     }
// }

class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
    ArrayList<Integer> res = new ArrayList<>(); 
    res.add(arr[0]);
    for(int i = 1; i < arr.length; i++){
        if(arr[i] != arr[i - 1]){
            res.add(arr[i]);
        }
    }
    return res;
    }
}