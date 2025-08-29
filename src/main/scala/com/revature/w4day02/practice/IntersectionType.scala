package com.revature.w4day02.practice

trait Printable:
  def print(): Unit

trait Identifiable:
  def id : String

def printDetails(obj: Printable & Identifiable): Unit =
  println(s"ID: ${obj.id}")

class User(val id : String, val name : String) extends Printable with Identifiable:
  def print(): Unit = println(s"User: $name")

@main def rumExample(): Unit = {
  val user = new User("101A", "Sindhu")
  printDetails(user)
}