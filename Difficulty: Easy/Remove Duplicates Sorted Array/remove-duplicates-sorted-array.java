// class Solution {
//     ArrayList<Integer> removeDuplicates(int[] arr) {
//         // code here
//         ArrayList<Integer> res = new ArrayList<>();
//       HashMap<Integer , Integer> map = new HashMap<>();
//       for(int e : arr){
//           if(!map.containsKey(e)){
//               map.put(e , 0);
//           }else{
//               int freq = map.get(e);
//               map.put(e , freq + 1);
//           }
//       }
//       for(int e : arr){
//           int freq = map.get(e);
//           if(freq > 1){
//             map.remove(e , freq - 1);
//             // res.add(e);
//           }else{
//               res.add(e);
//           }
//       }
//       return res;
//     }
// }


class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int e : arr) {
            if (!map.containsKey(e)) {
                res.add(e);
                map.put(e, 0);
            }
        }

        return res;
    }
}