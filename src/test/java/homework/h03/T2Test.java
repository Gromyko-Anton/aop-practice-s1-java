package homework.h03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class T2Test {
  @Test
  void solvesExamples() {
    T2 sol = new T2();
    assertEquals(19, sol.differenceOfSums(10, 3));
    assertEquals(-15, sol.differenceOfSums(5, 1));
  }
}
