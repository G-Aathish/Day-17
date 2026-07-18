class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return nums;
        }
        int repeat = nums[0];
        boolean seen = true;
        for (int i = 0; i < n; i++) {   
            if (repeat != nums[i]) {
                seen = false;
                break;
            }
        }
        if (seen) {
            return nums;
        }
        quickSort(nums, 0, n - 1);
        return nums;
    }
    private void quickSort(int[] A, int start, int end) {
        if (start < end) {
            int pivotIdx = partition(A, start, end);
            quickSort(A, start, pivotIdx - 1);
            quickSort(A, pivotIdx + 1, end);
        }
    }
    private int partition(int[] A, int start, int end){
        int mid = (start + end) / 2;
        int key = A[mid];
        A[mid] = A[end];
        A[end] = key;
        int t = start;
        for (int i = start; i <= end - 1; i++) {
            if (A[i] <= key) {
                int temp = A[i];
                A[i] = A[t];
                A[t] = temp;
                t++;
            }
        }
        A[end] = A[t];
        A[t] = key;
        return t;
    }
}