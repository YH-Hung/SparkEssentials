package part1recap

import scala.util.{Failure, Success}

object ScalaRecap {
    // values and variables
    val aBoolean: Boolean = false

    // expressions
    val anIfExpression = if (2 > 3) "bigger" else "smaller"

    // instructions vs expressions
    val theUnit = println("Hello, Scala")

    // functions
    def myFunction(x: Int) = 42

    // OOP
    class Animal
    class Cat extends Animal
    trait Carnivore {
        def eat(animal: Animal): Unit
    }

    class Crocodile extends Animal with Carnivore {
        override def eat(animal: Animal): Unit = println("Crunch!")
    }

    // singleton
    object MySingleton

    // companion object
    object Carnivore

    // generics
    trait MyList[A]

    // method notation
    val x = 1 + 2
    val y = 1.+(2)

    // Functional Programming
    val incrementer: Int => Int = x => x + 1
    val incremented = incrementer(142)

    // higher order functions
    val processedList = List(1,2,3).map(incrementer)

    // Pattern Matching
    val unknown: Any = 45
    val ordinal = unknown match {
        case 1 => "first"
        case 2 => "second"
        case _ => "unknown"
    }

    // try-catch
    try {
        throw new NullPointerException
    } catch {
        case e: NullPointerException => println("Caught a NullPointerException")
        case _ => "something else"
    }

    // Future
    import scala.concurrent.ExecutionContext.Implicits.global
    import scala.concurrent.Future
    val aFuture = Future {
        // some expensive computation, run on another thread
        42
    }

    aFuture.onComplete {
        case Success(value) => println(s"The value is $value")
        case Failure(exception) => println(s"Something went wrong: $exception")
    }

    // Partial functions
    val aPartialFunction = (x: Int) => x match {
        case 1 => 43
        case 8 => 56
        case _ => 999
    }

    // Implicits (Scala 3 given/using)

    // auto-injection by compiler
    def methodWithImplicit(implicit x: Int) = x + 43
    implicit val implicitInt = 67

    val implicitCall = methodWithImplicit

    // implicit conversions - implicit defs
    case class Person(name: String) {
        def greet = println(s"Hi my name is $name!")
    }
    implicit def fromStringToPersion(name: String) = Person(name)
    "Bob".greet // fromStringToPersion("Bob").greet

    // implicit conversions - implicit classes
    implicit class Dog(name: String) {
        def bark = println("Bark!")
    }
    "Lassie".bark

    /*
    - Local scope
    - imported scope
    - companion objects of the types involved in the method call
     */

}
