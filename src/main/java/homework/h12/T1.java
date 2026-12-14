package homework.h12;

import java.util.Arrays;

// 1051. Height Checker
// https://leetcode.com/problems/height-checker/
public class T1 {
    public int heightChecker(int[] heights) {
        int[] expected = heights.clone();
        Arrays.sort(expected);
        int count = 0;
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] != expected[i]) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        T1 solution = new T1();
        System.out.println(solution.heightChecker(new int[]{1, 1, 4, 2, 1, 3})); // 3
    }
}
