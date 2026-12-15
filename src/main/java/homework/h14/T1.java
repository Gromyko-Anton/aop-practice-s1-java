package homework.h14;

// 1047. Remove All Adjacent Duplicates In String
// https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
public class T1 {
  public String removeDuplicates(String s) {
    StringBuilder stack = new StringBuilder();
    for (char c : s.toCharArray()) {
      int last = stack.length() - 1;
      if (last >= 0 && stack.charAt(last) == c) {
        stack.deleteCharAt(last);
      } else {
        stack.append(c);
      }
    }
    return stack.toString();
  }

  public static void main(String[] args) {
    T1 sol = new T1();
    System.out.println(sol.removeDuplicates("abbaca")); // ca
    System.out.println(sol.removeDuplicates("azxxzy")); // ay
  }
}
