class Solution {
    public static int largest(int[] arr) {
        // code here
        int ele = arr[0];
               for (int e : arr) {
                   ele = Math.max(e, ele);
               }
               return ele;
    }
}
