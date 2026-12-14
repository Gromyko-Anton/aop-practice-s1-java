package homework.h01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class T2Test {
  @Test
  void solvesExamples() {
    T2 sol = new T2();
    assertEquals(3, sol.countOdds(3, 7));
    assertEquals(1, sol.countOdds(8, 10));
  }
}
