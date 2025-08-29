package com.revature.w4day02.practice

//immutability and pure function
object PureFunction extends App {

  val nums = List(1, 2, 3)
  val doubled = nums.map(_ * 2) // pure and immutable
  println(doubled)

}
