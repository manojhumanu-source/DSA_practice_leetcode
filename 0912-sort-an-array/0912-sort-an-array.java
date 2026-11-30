class Solution {

    public int[] sortArray(int[] nums) {
        int[] temp = new int[nums.length];
        divide(nums, temp, 0, nums.length - 1);
        return nums;
    }

    public void divide(int[] a, int[] temp, int li, int hi) {

        if (li >= hi) return;

        int mid = li + (hi - li) / 2;

        divide(a, temp, li, mid);
        divide(a, temp, mid + 1, hi);

        merge(a, temp, li, mid, hi);
    }

    public void merge(int[] a, int[] temp, int li, int mid, int hi) {

        int left = li;
        int right = mid + 1;
        int index = li;

        while (left <= mid && right <= hi) {
            if (a[left] <= a[right]) {
                temp[index++] = a[left++];
            } else {
                temp[index++] = a[right++];
            }
        }

        while (left <= mid) {
            temp[index++] = a[left++];
        }

        while (right <= hi) {
            temp[index++] = a[right++];
        }

        for (int i = li; i <= hi; i++) {
            a[i] = temp[i];
        }
    }
}