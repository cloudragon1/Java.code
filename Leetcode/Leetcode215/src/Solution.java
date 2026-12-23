import java.util.Random;

class Solution {
    private static final Random rand = new Random();
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int targetIndex = n - k;
        int left = 0;
        int right = n - 1;
        while (true) {
            int i = partition(nums, left, right);
            if (i == targetIndex) {
                return nums[i];
            } else {
                if (i > targetIndex) {
                    right = i - 1;
                } else {
                    left = i + 1;
                }
            }
        }
    }
    private int partition(int[] nums, int left, int right) {
        int i = rand.nextInt(left, right + 1);
        int pivot = nums[i];
        swap(nums, i, left);
        i = left + 1;
        int j = right;
        while (true) {
            while (i <= j && nums[i] < pivot) {
                i++;
            }
            while (i <= j && nums[j] > pivot) {
                j--;
            }
            if (i >= j) {
                break;
            }
            swap(nums, i, j);
            i++;
            j--;
        }
        swap(nums, left, j);
        return j;
    }
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}