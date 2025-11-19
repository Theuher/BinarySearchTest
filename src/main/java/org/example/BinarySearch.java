package org.example;
public class BinarySearch {
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left - right) / 2;   // MUTATION
            mid = Math.abs(mid);            // avoid index negative
            if (mid >= arr.length) mid = arr.length - 1;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}

