package com.revature.w4day02.practice

//HOF - higher order functions
//takes one or more functions as parameters
//returns a function as result
//example for functional programming (highlight is our function)
object HOF extends App {

  def operate(f: Int => Int, x: Int): Int = f(x)
  def twiceApply(f: Int => Int, x: Int): Int = f(f(x))

  val result = operate(x => x * x, 6)//36

  //x => x * x, --> first argument - f(x)
  //x = 5
  println(result)

  val exp2 = twiceApply(x => x * 3, 3) //27
  println(exp2)
}

//operate is a function that:
//takes a function f as its first argument (f:Int => Int )
//Takes an integer x as its second argument
//takes x value and performs the function f(x) and returns value to operate function
