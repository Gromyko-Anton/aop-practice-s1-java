package homework.h13;

// 2529. Maximum Count of Positive Integer and Negative Integer
// https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
public class T2 {
  public int maximumCount(int[] nums) {
    int positive = 0;
    int negative = 0;
    for (int num : nums) {
      if (num > 0) {
        positive++;
      } else if (num < 0) {
        negative++;
      }
    }
    return Math.max(positive, negative);
  }

  public static void main(String[] args) {
    T2 sol = new T2();
    System.out.println(sol.maximumCount(new int[] {-2, -1, -1, 1, 2, 3})); // 3
    System.out.println(sol.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2})); // 3
    System.out.println(sol.maximumCount(new int[] {5, 20, 66, 1314})); // 4
  }
}
