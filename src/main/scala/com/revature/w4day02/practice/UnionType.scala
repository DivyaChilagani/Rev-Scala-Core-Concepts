package com.revature.w4day02.practice

object UnionType extends App {

  def parseNumber(input : String): Int | String =
    try input.toInt
    catch case _: NumberFormatException => s"Not a Number: $input"

  val result1 = parseNumber("123")
  println(result1)
  val result2 = parseNumber("abc23")
  println(result2)
  val result3 = parseNumber("asrf")
  println(result3)

}
