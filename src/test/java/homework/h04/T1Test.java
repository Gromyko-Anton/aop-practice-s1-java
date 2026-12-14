package homework.h04;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void solvesExamples() {
    T1 sol = new T1();
    assertEquals(2, sol.hammingDistance(1, 4));
    assertEquals(1, sol.hammingDistance(3, 1));
  }
}
