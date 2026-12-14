package homework.h01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void solvesExamples() {
    T1 sol = new T1();
    assertEquals(10, sol.smallestEvenMultiple(5));
    assertEquals(6, sol.smallestEvenMultiple(6));
  }
}
