package homework.h16;

// 997. Find the Town Judge
// https://leetcode.com/problems/find-the-town-judge/
public class T2 {
  public int findJudge(int n, int[][] trust) {
    int[] balance = new int[n + 1];
    for (int[] pair : trust) {
      balance[pair[0]]--;
      balance[pair[1]]++;
    }
    for (int person = 1; person <= n; person++) {
      if (balance[person] == n - 1) {
        return person;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    T2 sol = new T2();
    System.out.println(sol.findJudge(2, new int[][] {{1, 2}})); // 2
    System.out.println(sol.findJudge(3, new int[][] {{1, 3}, {2, 3}})); // 3
    System.out.println(sol.findJudge(3, new int[][] {{1, 3}, {2, 3}, {3, 1}})); // -1
  }
}
