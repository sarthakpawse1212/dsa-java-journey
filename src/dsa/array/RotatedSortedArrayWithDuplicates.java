package dsa.array;


// https://leetcode.com/problems/search-in-rotated-sorted-array-ii/

// Come back to this questions - It works on local but not working on leetcode
// Try without finding pivot

public class RotatedSortedArrayWithDuplicates {
    public static void main(String[] args) {

        // [1,0,1,1,1] -- Issue for this case only
        int [] arr = {2,5,6,0,0,1,2};
        int target = 0;

        boolean ans = search(arr, target);
        System.out.println(ans);
    }

    static boolean search(int[] nums, int target) {

        int pivot = findPivot(nums);
        if(pivot != -1 && nums[pivot] == target){
            return true;
        }

        boolean ans = binarySearch(nums, target, 0, pivot);
        if(!ans){
            ans = binarySearch(nums, target, pivot + 1, nums.length - 1);
        }

        return ans;

    }

    static int findPivot(int[] nums){
        int start = 0;
        int end = nums.length - 1;

        while(start <= end) {
            int mid = start + (end - start) / 2;
            if(mid < end && nums[mid] > nums[mid + 1]){
                return mid;
            }
            if(mid > start && nums[mid] < nums[mid - 1]){
                return mid - 1;
            }
            if(nums[start] == nums[mid] && nums[end] == nums[mid]){
                if(start < end && nums[start] > nums[start + 1]){
                    return start;
                }
                start++;
                if(start <= end && nums[end] < nums[end -1]){
                    return end - 1;
                }
                end--;
            } else {

                if (nums[mid] <= nums[start]) {
                    end = mid - 1;
                }

                else {
                    start = mid + 1;
                }
            }
        }

        return -1;
    }

    static boolean binarySearch(int[] nums, int target, int start, int end){
        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(nums[mid] > target) {
                end = mid -1;
            } else if(nums[mid] < target){
                start = mid + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
