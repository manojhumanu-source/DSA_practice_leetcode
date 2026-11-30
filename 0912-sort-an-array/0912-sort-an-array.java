
class Solution {

    public int[] sortArray(int[] nums) {
        divide(nums, 0, nums.length - 1);
        return nums;
    }

    public static void divide(int[] a, int li, int hi) {

        if (li < hi) {
            int mid = (li + hi) / 2;
            divide(a, li, mid);
            divide(a, mid + 1, hi);
            merge(a, li, mid, hi);
        }
    }

    public static void merge(int[] a, int li, int mid, int hi) {

        int[] temp = new int[hi - li + 1];
        int left = li;
        int right = mid + 1;
        int index = 0;
        while (left <= mid && right <= hi) {
          if (a[left] <= a[right]) {
                temp[index] = a[left];
                left++;
            } else {
                temp[index] = a[right];
                right++;
            }

            index++;
        }
        while (left <= mid) {
            temp[index++] = a[left++];
        }
        while (right <= hi) {
            temp[index++] = a[right++];
        }
        for (int i = 0; i < temp.length; i++) {
            a[li + i] = temp[i];
        }
    }
}
