
package dsa.array;

public class FIndInMountainArray {

    // Pattern: Find Peak + Binary Search on Both Halves
    // https://leetcode.com/problems/find-in-mountain-array/

    public static void main(String[] args) {

        int[] mountainArr = {0, 5, 3, 1};
        int target = 1;

        // Step 1: Find the mountain peak
        int peak = findPeakEle(mountainArr);

        // Step 2: Search ascending half first (smallest index)
        int ans = orderAgnosticBinarySearch(
                mountainArr, target, 0, peak, true
        );

        // Step 3: If not found, search descending half
        if (ans == -1) {
            ans = orderAgnosticBinarySearch(
                    mountainArr, target, peak + 1,
                    mountainArr.length - 1, false
            );
        }

        System.out.println(ans);
    }

    // Binary Search for both ascending and descending arrays
    static int orderAgnosticBinarySearch(
            int[] arr, int target, int start, int end,
            boolean isAscending
    ) {

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (target == arr[mid]) {
                return mid;
            }

            // Ascending: smaller left, larger right
            if (isAscending) {
                if (target > arr[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }

            // Descending: larger left, smaller right
            else {
                if (target < arr[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    // Find peak using Binary Search (Mountain Array Pattern)
    static int findPeakEle(int[] mountainArr) {

        int start = 0;
        int end = mountainArr.length - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            // Descending slope: peak is at mid or left
            if (mountainArr[mid] > mountainArr[mid + 1]) {
                end = mid;
            }

            // Ascending slope: peak is on the right
            else {
                start = mid + 1;
            }
        }

        // Start and end meet at the peak
        return start;
    }
}
