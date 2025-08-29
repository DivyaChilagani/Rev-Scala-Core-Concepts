package com.revature.w4day02.practice

object Monads extends App {

  val result = for
    a <- Some(2) //for comprehension == <-
    b <- Some(3)
  yield a * b
  println(result)

}

object sample extends App {
  def getUser(Id: Int): Option[String] = Some("Sindhu")

  def getEmail(user: String): Option[String] = Some(s"$user@gmail.com")

  val email = for
    user <- getUser(1)
    email <- getEmail(user)
  yield email

  println(email)
}
