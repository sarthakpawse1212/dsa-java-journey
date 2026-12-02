package dsa.array;

public class BinarySearchAmazonQuestion {
    public static void main(String[] args) {

        // Refer: Find position of an element in an infinite sorted array
        // https://www.geeksforgeeks.org/dsa/find-position-element-sorted-array-infinite-numbers/

        // We don't know the array size, so we cannot directly define start and end.

        // Idea: Start with a small window [0, 1] and expand it exponentially.
        // Double the window size until the target falls within the range.

        // Think of it as reverse Binary Search: expand first, then search.

        int[] arr = {1, 3, 5, 8, 10, 12, 15, 18, 21};

        int target = 1;
        System.out.println(ans(arr, target));
    }

    static int ans(int[] arr, int target){
        // Start with a small window: [0, 1]
        int start = 0;
        int end = 1;

        while(target > arr[end]){
            // this is my new start
            int newStart = end + 1;
            // end - start + 1 → Current window size.
            // * 2 → Double the window size.
            // end + ... → Move the end forward.
            end = end + (end - start + 1) * 2; // Doubling the range till target is greater than end
            start = newStart;
        }

        // Target must lie within this window (if it exists).
        return binarySearch(arr, target, start, end);
    }

    static int binarySearch(int[] arr, int target, int start, int end) {

        while (start <= end){
            int mid = start + (end - start) / 2;

            if(target < arr[mid]) {
                end = mid - 1; // Target is in the left half.
            } else if(target > arr[mid]){
                start = mid + 1; // Target is in the right half.
            } else {
                return mid; // Target found.
            }
        }

        return -1; // Target not found.
    }
}
