package homework.h12;

import java.util.Arrays;

// 1122. Relative Sort Array
// https://leetcode.com/problems/relative-sort-array/
public class T2 {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        for (int x : arr1) {
            count[x]++;
        }
        int[] result = new int[arr1.length];
        int idx = 0;
        for (int x : arr2) {
            while (count[x] > 0) {
                result[idx++] = x;
                count[x]--;
            }
        }
        for (int x = 0; x < count.length; x++) {
            while (count[x] > 0) {
                result[idx++] = x;
                count[x]--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        T2 solution = new T2();
        int[] arr1 = {2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19};
        int[] arr2 = {2, 1, 4, 3, 9, 6};
        System.out.println(Arrays.toString(solution.relativeSortArray(arr1, arr2)));
        // [2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19]
    }
}