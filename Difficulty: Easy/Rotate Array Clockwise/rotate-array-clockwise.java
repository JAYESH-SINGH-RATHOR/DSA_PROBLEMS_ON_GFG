class Solution {
    public void rotateclockwise(int[] arr, int k) {
        int len = arr.length;
        if (len <= 1) return;

        k = k % len;
        if (k == 0) return;

        int n = len - k;
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        // First part: 0 to len - k - 1
        for (int i = 0; i < n; i++) {
            q1.add(arr[i]);
        }

        // Last k elements: len - k to len - 1
        for (int i = n; i < len; i++) {
            q2.add(arr[i]);
        }

        // Put q2 elements first, then q1 elements back into arr
        int idx = 0;
        while (!q2.isEmpty()) {
            arr[idx++] = q2.remove();
        }
        while (!q1.isEmpty()) {
            arr[idx++] = q1.remove();
        }
    }
}
