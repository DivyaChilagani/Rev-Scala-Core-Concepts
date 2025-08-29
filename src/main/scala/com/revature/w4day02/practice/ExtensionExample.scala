package com.revature.w4day02.practice
case class Circle (x: Double, y: Double, radius: Double)

extension (c: Circle)
  def circumference: Double = c.radius * math.Pi * 2

object ExtensionExample extends App {

  val myCircle = Circle(0, 0, 5)
  val circle = myCircle.circumference

  println(s"Circumference: $circle")

}
