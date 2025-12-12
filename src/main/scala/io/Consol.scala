package io

import model.*
import service.*

import scala.annotation.tailrec
import scala.util.Try


object Console {

  // Наше меню
  sealed trait DrinkKind { def label: String }
  case object DK_BlackTea extends DrinkKind { val label = "Черный чай" }
  case object DK_GreenTea extends DrinkKind { val label = "Зеленый чай" }
  case object DK_BlackCoffee extends DrinkKind { val label = "Черный кофе" }
  case object DK_CoffeeWithMilk extends DrinkKind { val label = "Черный кофе с козьим молочком" }

  val drinkKinds: List[DrinkKind] = List(DK_BlackTea, DK_GreenTea, DK_BlackCoffee, DK_CoffeeWithMilk)

  val teaManufacturers: List[Manufacturer] = List(AhmadTea, Lipton, BabaNina)
  val coffeeManufacturers: List[Manufacturer] = List(Nestle, Jacobs, Starbucks)

  val additiveOptions: List[Additive] = List(Sugar, Caramel)

  // Печатем прайс лист
  def showPriceList(): Unit = {
    import PriceList._
    println("\n=== ПРАЙС ЛИСТ ===")
    println("Все цены в ₸ (Тенге)")
    println("Цена самих напитков (без наценки капитала):")
    drinkBaseDescription()
    println("\nНаценка капитала:")
    manufacturerPrices.foreach { case (m, p) => println(s"- ${showManufacturer(m)}: $p") }
    println("\nДобавки:")
    additivePrices.foreach { case (a, p) => println(s"- ${showAdditive(a)}: $p") }
    println("==================\n")
  }

  private def drinkBaseDescription(): Unit = {
    PriceList.drinkPrices.foreach { case (k, v) =>
      println(s"- $k : $v")
    }
  }

  private def showManufacturer(m: Manufacturer): String = m match {
    case AhmadTea  => "AhmadTea"
    case Lipton    => "Lipton"
    case BabaNina  => "Баба Нина"
    case Nestle    => "Nestle"
    case Jacobs    => "Jacobs"
    case Starbucks => "Starbucks"
  }

  private def showAdditive(a: Additive): String = a match {
    case Sugar   => "Сахар (1 чайная ложка)"
    case Caramel => "Соленая карамель"
  }

  // read next line from iterator with prompt; returns trimmed string
  private def promptNext(inputs: Iterator[String], msg: String): String = {
    println(msg)
    if (inputs.hasNext) inputs.next().trim
    else {
      // исчерпали итератор???
      ""
    }
  }

  // Приводит к инту
  private def parseInt(s: String): Option[Int] =
    Try(s.toInt).toOption


  /**
  * Ниже в функциях я применил @tailrec - это аннотация такая.
  *
  * Вообще... она нужна, чтобы показать компилятору, что функция ниже
  * является рекурсивной хвостовой (в названии так и записано собсна).
  *
  * Зачем оно надо вообще? Ну, у меня была эфимерная задача по возможности избавиться от циклов,
  * вот я и избавился... Только я не до конца разобрался, как именно она работает, вроде там все равно компилятор формирует циклы...
  * Короче: на "бумаге" их нет, я что-то типо доволен (нет).
  * */

// Ниже функции с @tailrec будут пытать пользователя, пока он не скажет стоп-слово.

  // Выбираем тип напитка (пытает пользователя, пока тот не скажет все верно)
  @tailrec
  def chooseDrinkKind(inputs: Iterator[String]): DrinkKind = {
    println("Выберите тип напитка:")
    drinkKinds.zipWithIndex.foreach { case (dk, idx) =>
      println(s"${idx + 1}. ${dk.label}")
    }
    val line = promptNext(inputs, "Ваш выбор (номер):")
    parseInt(line) match {
      case Some(n) if n >= 1 && n <= drinkKinds.length => drinkKinds(n - 1)
      case _ =>
        println("Неправильно! Еще раз!")
        chooseDrinkKind(inputs)
    }
  }

  // Выбираем производителя. Тут есть второе поле: тип напитка - это значит, что
  // функция эта выбирает производителя согласно и типу напитка
  @tailrec
  def chooseManufacturer(inputs: Iterator[String], dk: DrinkKind): Manufacturer = {
    val options = dk match {
      case DK_BlackTea | DK_GreenTea => teaManufacturers
      case DK_BlackCoffee | DK_CoffeeWithMilk => coffeeManufacturers
    }
    println("Выбери производителя:")
    options.zipWithIndex.foreach { case (m, idx) =>
      println(s"${idx + 1}. ${showManufacturer(m)}")
    }
    val line = promptNext(inputs, "Ваш выбор (номер):")
    parseInt(line) match {
      case Some(n) if n >= 1 && n <= options.length => options(n - 1)
      case _ =>
        println("Неправильно! Еще раз!")
        chooseManufacturer(inputs, dk)
    }
  }

  // Выбираем добавки (пока пользователь не скажет стоп-слово: "0")
  def chooseAdditives(inputs: Iterator[String]): List[Additive] = {
    @tailrec
    def loop(acc: List[Additive]): List[Additive] = {
      println("Выберите добавку. Или '0', если не хотите:")
      additiveOptions.zipWithIndex.foreach { case (a, idx) =>
        println(s"${idx + 1}. ${showAdditive(a)}")
      }

      println("Как скажите... Ноль, так ноль.")
      val line = promptNext(inputs, "Ваш выбор:")
      parseInt(line) match {
        case Some(0) => acc.reverse
        case Some(n) if n >= 1 && n <= additiveOptions.length =>
          val chosen = additiveOptions(n - 1)
          println(s"Добавлено ${showAdditive(chosen)}")
          loop(chosen :: acc)
        case _ =>
          println("Неправильно! Еще раз!")
          loop(acc)
      }
    }
    loop(Nil)
  }

  // Подтверждающая функция (да/нет)
  @tailrec
  def confirmYesNo(inputs: Iterator[String], prompt: String): Boolean = {
    val line = promptNext(inputs, s"$prompt (y/n):")
    line.toLowerCase match {
      case "y" | "yes" => true
      case "n" | "no"  => false
      case _ =>
        println("Укажи только y или n.")
        confirmYesNo(inputs, prompt)
    }
  }


// Тут другие функции - создатель и два отображателя
  // Это создатель напитка
  def createDrink(kind: DrinkKind, manufacturer: Manufacturer, additives: List[Additive]): Drink = kind match {
    case DK_BlackTea => BlackTea(manufacturer, additives)
    case DK_GreenTea => GreenTea(manufacturer, additives)
    case DK_BlackCoffee => BlackCoffee(manufacturer, additives)
    case DK_CoffeeWithMilk => CoffeeWithMilk(manufacturer, additives)
  }

  // Отображатель напитков
  def renderDrink(d: Drink): String = {
    val kind = d.getClass.getSimpleName
    val m = showManufacturer(d.manufacturer)
    val adds = if (d.additives.isEmpty) "(нету добавок)" else d.additives.map(showAdditive).mkString(", ")
    s"$kind от $m с $adds (цена: ${PriceCalculator.price(d)})"
  }

  // Отображатель меню
  def renderMenu(menu: List[Drink]): Unit = {
    if (menu.isEmpty) println("Меню пустое! Ну заказал бы хоть что-нибудь :(")
    else {
      println("=== ВАШ ЗАКАЗ ===")
      menu.zipWithIndex.foreach { case (d, i) =>
        println(s"${i + 1}. ${renderDrink(d)}")
      }
      println(s"Итого: ${PriceCalculator.total(menu)}")
    }
  }
}