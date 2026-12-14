package homework.h02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class T2Test {
  @Test
  void solvesExamples() {
    T2 sol = new T2();
    assertTrue(sol.isSameAfterReversals(526));
    assertFalse(sol.isSameAfterReversals(1800));
  }
}
