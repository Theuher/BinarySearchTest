package org.example;
public class BinarySearch {
     public static int binarySearch(int[] arr, int target) {
         int left = 0;                     // D:left@5
         int right = arr.length - 1;       // D:right@6
         while (left <= right) {           // U:left@8 (p-use), U:right@8 (p-use)
             int mid = (left + right) / 2; // D:mid@9
             if (arr[mid] == target) {     // U:arr@10 (c-use), U:target@10 (c-use), U:mid@10 (c-use)
                                 return mid;              // U:mid@11 (c-use)
                             } else if (arr[mid] < target) { // U:arr@12 (c-use)
                                 left = mid + 1;          // D:left@13
                             } else {
                                 right = mid - 1;         // D:right@15
                            }
                     }
                 return -1;
             }
 }
