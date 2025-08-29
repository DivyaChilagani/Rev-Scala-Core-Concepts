package com.revature.w4day02.practice

object PatternMatching extends App {

  def describe(x: Any): String = x match
    case 0 => "Zero"
    case _: Int => "An Integer"
    case _ => "Something else"

  val s = describe(4)
  val s2 = describe("ksenf")
  val v1 = describe(0)
  println(s)
  println(s2)
  println(v1)
}
