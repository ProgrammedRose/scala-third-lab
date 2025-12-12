package model


sealed trait Manufacturer

// Тут производители чая
case object AhmadTea extends Manufacturer
case object Lipton extends Manufacturer
case object BabaNina extends Manufacturer

// А тут кофе
case object Nestle extends Manufacturer
case object Jacobs extends Manufacturer
case object Starbucks extends Manufacturer