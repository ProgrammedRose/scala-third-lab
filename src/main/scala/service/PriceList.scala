package service

import model._

object PriceList {

  type Price = BigDecimal

  // Цена производителей
  val manufacturerPrices: Map[Manufacturer, Price] = Map(
    AhmadTea    -> BigDecimal(508),
    Lipton      -> BigDecimal(345),
    BabaNina    -> BigDecimal(-500),

    Nestle      -> BigDecimal(670),
    Jacobs      -> BigDecimal(780),
    Starbucks   -> BigDecimal(1238)
  )

  // Базовая надбавка за тип напитка (чёрный/зелёный, кофе/кофе с молоком)
  val drinkPrices: Map[Class[_ <: Drink], Price] = Map(
    classOf[BlackTea]        -> BigDecimal(1780),
    classOf[GreenTea]        -> BigDecimal(1790),

    classOf[BlackCoffee]     -> BigDecimal(3450),
    classOf[CoffeeWithMilk]  -> BigDecimal(3980)
  )

  // Цены добавок
  val additivePrices: Map[Additive, Price] = Map(
    Sugar   -> BigDecimal(100),
    Caramel -> BigDecimal(300)
  )
}
