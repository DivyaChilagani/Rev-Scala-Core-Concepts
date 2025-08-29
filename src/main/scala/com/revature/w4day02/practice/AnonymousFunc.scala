package com.revature.w4day02.practice

@main def AnonymousFunc: Unit = {
  val square = (x: Int) => x * x //Anonymous --- lambda expression
  //without using variable also can apply to anonymous function
  val result = List(1, 2, 3).map((x: Int) => x * 2)
  println(result)
  println(square(5))//25
}