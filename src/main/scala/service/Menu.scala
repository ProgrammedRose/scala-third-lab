package service

import model._
import service.PriceCalculator

object Menu {
  
  type Menu = List[Drink]
  type Price = BigDecimal
  
  
  // Создает пустое меню
  def empty: Menu = Nil

  // меню из списка...
  def fromList(items: List[Drink]): Menu = items

  // Добавляет напиток в конец
  def add(menu: Menu, drink: Drink): Menu =
    menu :+ drink
}
