package dsa.array;

import java.util.Arrays;

public class BinarySearchQuestions {
    // Celing of number

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 12, 18, 20, 24};

        int target = 25;

        // Q1: Find ceiling of number
        // the smallest element in the array that is greater than or equal to x
        int ans = findCelingNumber(arr, target);
        //System.out.println(ans);

        // Q2: Find floor of number
        // largest element in the array that is less than or equal to x
        int ans2 = findFloorNumber(arr, target);
        //System.out.println(ans2);

        // Q:3 https://leetcode.com/problems/find-smallest-letter-greater-than-target/

        char[] letters = new char[]{'c', 'f', 'j'};
        char target2 = 'c';

        char ans3 = greaterThanTarget(letters, target2);
        //System.out.println(ans3);

        // Q:4 https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

        int[] nums = new int[]{5, 7, 7, 7, 7, 8, 8, 10};
        int target3 = 7;

        int[] ans4 = searchRange(nums, target3);
        System.out.println(Arrays.toString(ans4));
    }

    static int[] searchRange(int[] nums, int target) {
        int[] ans = {-1, -1};

        int first = search(nums, target, true);
        int last = search(nums, target, false);

        ans[0] = first;
        ans[1] = last;

        return ans;
    }

    static int search(int[] nums, int target, boolean isFirstSearch) {
        int initialans = -1;
        int start = 0;
        int end = nums.length -1;

        while(start <= end) {
            int mid = start + (end - start) / 2;
            if(target < nums[mid]){
                end = mid - 1;
            } else if (target > nums[mid]){
                start = mid + 1;
            } else {
                initialans = mid;
                if(isFirstSearch){
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }

        return initialans;
    }

    // https://leetcode.com/problems/find-smallest-letter-greater-than-target/
    static char greaterThanTarget(char[] letters, char target2) {
        int start = 0;
        int end = letters.length - 1;

        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(target2 < letters[mid]){
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return letters[start];
    }

    static int findFloorNumber(int[] arr, int target) {
        // If target is greater than all elements from the array
        if(target < arr[arr.length - 1]){
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(target > arr[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return end;
    }

    static int findCelingNumber(int[] arr, int target) {
        // If target is smaller than all elements from the array
        if(target > arr[arr.length - 1]){
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;

        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(target > arr[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return start;
    }

}
