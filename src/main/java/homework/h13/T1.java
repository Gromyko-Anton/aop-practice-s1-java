package homework.h13;

// 278. First Bad Version
// https://leetcode.com/problems/first-bad-version/
public class T1 {
  private final int firstBad;

  public T1(int firstBad) {
    this.firstBad = firstBad;
  }

  // На LeetCode цей метод надає система; тут він імітує її.
  boolean isBadVersion(int version) {
    return version >= firstBad;
  }

  public int firstBadVersion(int n) {
    int left = 1;
    int right = n;
    while (left < right) {
      int mid = left + (right - left) / 2;
      if (isBadVersion(mid)) {
        right = mid;
      } else {
        left = mid + 1;
      }
    }
    return left;
  }

  public static void main(String[] args) {
    System.out.println(new T1(4).firstBadVersion(5)); // 4
    System.out.println(new T1(1).firstBadVersion(1)); // 1
  }
}
