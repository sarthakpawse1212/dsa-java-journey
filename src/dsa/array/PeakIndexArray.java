package dsa.array;

public class PeakIndexArray {
    // https://leetcode.com/problems/peak-index-in-a-mountain-array/
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 3, 2, 1};
        int index = peakIndexInMountainArray(arr);
        System.out.println(index);
    }

    /*
    Going uphill → Move right.
    Going downhill → Move left (keep mid).
    When start == end → Peak found.
     */
    static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        // Find the highest point (peak) using Binary Search.
        while(start < end){
            int mid = start + (end - start) / 2;
            if(arr[mid] > arr[mid + 1]){
                // We are going downhill, so peak is at mid or on its left.
                end = mid;
            } else {
                // We are going uphill, so peak is on the right.
                start = mid + 1;
            }
        }
        // Start and end meet at the peak index.
        return start;
    }
}


