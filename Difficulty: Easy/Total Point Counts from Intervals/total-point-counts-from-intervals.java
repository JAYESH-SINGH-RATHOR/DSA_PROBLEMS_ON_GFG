
// bruteforce way

// class Solution {
//     public int[] pointCounts(int n, int[][] intervals) {
//         // code here
//         int res[] = new int[n];
//         Arrays.fill(res , 0);
//           for(int e[] : intervals){
//               int left = e[0];
//               int right = e[1];
//               int count = e[2];
//               for(int j = left; j <= right; j++){
//                   res[j] += count;
//           }
//       }
//       return res;
//     }
// }


// optimized ways 

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int res[] = new int[n];
        for(int e[] : intervals){
            int left = e[0];
            int right = e[1];
            int count = e[2];
            res[left] += count;
            if(right + 1 < n){
                res[right + 1] -= count;
            }
        }
        for(int i = 1; i < n; i++){
            res[i] += res[i - 1];
        }
        return res;
    }
}