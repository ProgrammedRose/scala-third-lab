package service

import model._
import service.PriceList._

object PriceCalculator {

  type Price = BigDecimal

  // Базовая цена напитка без добавок
  def drinkPrice(drink: Drink): Price = {
    val drinkPrice = drinkPrices.getOrElse(drink.getClass, BigDecimal(0))
    val manufacturerPrice = manufacturerPrices.getOrElse(drink.manufacturer, BigDecimal(0))
    drinkPrice + manufacturerPrice
  }

  // Цена конкретной добавки
  def additivePrice(add: Additive): Price =
    additivePrices.getOrElse(add, BigDecimal(0))

  // Цена конкретного напитка: базовая + добавки
  def price(drink: Drink): Price = {
    val base = drinkPrice(drink)
    val adds = drink.additives.map(additivePrice).sum
    base + adds
  }

  // Итоговая сумма за список напитков
  def total(menu: List[Drink]): Price =
    menu.map(price).sum
}
