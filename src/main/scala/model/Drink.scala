package model


// Функции в sealed trait - не функции... 
sealed trait Drink {
  def manufacturer: Manufacturer
  def additives: List[Additive]
}

/**
* Как я понял, конструкции ниже являются что-то типо функциями,
* хотя на самом деле - конструкторы с параметрами, но их можно вызвать как функции...
* Интересная штука конечно...
* */
sealed trait Tea extends Drink

case class BlackTea(
                     manufacturer: Manufacturer,
                     additives: List[Additive] = Nil
                   ) extends Tea

case class GreenTea(
                     manufacturer: Manufacturer,
                     additives: List[Additive] = Nil
                   ) extends Tea


sealed trait Coffee extends Drink

case class BlackCoffee(
                        manufacturer: Manufacturer,
                        additives: List[Additive] = Nil
                      ) extends Coffee

case class CoffeeWithMilk(
                           manufacturer: Manufacturer,
                           additives: List[Additive] = Nil
                         ) extends Coffee