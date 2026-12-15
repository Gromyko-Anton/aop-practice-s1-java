package homework.h14;

import java.util.ArrayDeque;
import java.util.Deque;

// 232. Implement Queue using Stacks
// https://leetcode.com/problems/implement-queue-using-stacks/
public class T2 {
  private final Deque<Integer> in = new ArrayDeque<>();
  private final Deque<Integer> out = new ArrayDeque<>();

  public void push(int x) {
    in.push(x);
  }

  public int pop() {
    moveIfNeeded();
    return out.pop();
  }

  public int peek() {
    moveIfNeeded();
    return out.peek();
  }

  public boolean empty() {
    return in.isEmpty() && out.isEmpty();
  }

  private void moveIfNeeded() {
    if (out.isEmpty()) {
      while (!in.isEmpty()) {
        out.push(in.pop());
      }
    }
  }

  public static void main(String[] args) {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    System.out.println(queue.peek()); // 1
    System.out.println(queue.pop()); // 1
    System.out.println(queue.empty()); // false
  }
}
