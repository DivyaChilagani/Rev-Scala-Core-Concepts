package com.revature.w4day02.testing

class Calculator {

  def add(a:Int, b:Int): Int = a + b
  
  def multipy(a:Int, b:Int): Int = a * b
  
  def divide(a:Int, b:Int): Int =
    if (b == 0) throw IllegalArgumentException("Cannot divide with zero");
    else a / b

}
