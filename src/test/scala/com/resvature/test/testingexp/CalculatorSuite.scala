package com.resvature.test.testingexp

import com.revature.w4day02.testing.Calculator
import munit.FunSuite

class CalculatorSuite extends FunSuite {
  val calc = new Calculator
  test("Addition of 3 and 4 should be 7") {
    assertEquals(calc.add(3, 4), 7)
  }

  test("Multiplication of 10 and 5 should return 50") {
    assertEquals(calc.multipy(10, 5), 50)
  }

  test("Division of 20 by 2 should return 10") {
    assertEquals(calc.divide(20, 2), 10)
  }

  test("Division by zero should thrw IllegalArgumentException") {
    intercept[IllegalArgumentException] {
      calc.divide(10, 0)
    }
  }
}
