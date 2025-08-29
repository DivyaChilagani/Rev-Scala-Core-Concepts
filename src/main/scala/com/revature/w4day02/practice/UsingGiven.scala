package com.revature.w4day02.practice

def printValue(using name : String): Unit =
  println(s"Hello $name")

@main def greet(): Unit =
  given name : String = "Divya"
  printValue