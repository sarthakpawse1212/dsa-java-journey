
package dsa.array;

public class RotatedSortedArray {

    // Pattern: Find Pivot + Binary Search on Both Halves
    // https://leetcode.com/problems/search-in-rotated-sorted-array/description/

    public static void main(String[] args) {

        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 6;

        int ans = search(arr, target);
        System.out.println(ans);
    }

    static int search(int[] nums, int target) {

        // Step 1: Find pivot (largest element)
        int piv = findPivit(nums);

        // Step 2: Check if pivot itself is the target
        if (piv != -1 && nums[piv] == target) {
            return piv;
        }

        // Step 3: Search in left sorted half
        int ans = binarySearch(nums, target, 0, piv);

        // Step 4: If not found, search in right sorted half
        if (ans == -1) {
            ans = binarySearch(
                    nums, target, piv + 1, nums.length - 1
            );
        }

        return ans;
    }

    // Normal Binary Search on a sorted range
    static int binarySearch(int[] arr, int target, int start, int end) {

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }

        return -1;
    }

    // Find Pivot = Largest element before rotation
    private static int findPivit(int[] arr) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            // Mid is the pivot if it is greater than next element
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            // Previous element is the pivot if mid is smaller
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            // Left side is unsorted, search in left half
            if (arr[mid] <= arr[start]) {
                end = mid - 1;
            }

            // Left side is sorted, search in right half
            else {
                start = mid + 1;
            }
        }

        return -1;
    }
}
