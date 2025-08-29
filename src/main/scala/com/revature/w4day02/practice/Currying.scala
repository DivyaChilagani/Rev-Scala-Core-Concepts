package com.revature.w4day02.practice

//currying
object Currying extends App {

  def multiply(x: Int)(y: Int): Int = x * y

  val result = multiply(2)(5)
  println(result)

}

//partial application
object Partial extends App {
  def add(s: Int, t: Int): Int = s + t
  val addst = add(5, _:Int)
  println(addst(5))
}

//currying and partial application
object both extends App {
  def greet(greeting: String)(name: String): String = s"$greeting, $name"

  val sayHello = greet("Hello") //partially applied
  println(sayHello("Divya!"))
}