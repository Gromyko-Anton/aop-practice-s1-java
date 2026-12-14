package homework.h03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void solvesExamples() {
    T1 sol = new T1();
    assertEquals(2500.0, sol.average(new int[] {4000, 3000, 1000, 2000}), 1e-5);
  }
}
