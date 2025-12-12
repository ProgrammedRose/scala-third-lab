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
  
  
// Нагенеренные функции для меню - они бесполезны...

  sealed trait MenuError {
    def message: String
  }
  final case class IndexOutOfRange(index: Int, size: Int) extends MenuError {
    val message: String = s"Index $index out of range [0, ${size - 1}]"
  }
  case object EmptyMenu extends MenuError {
    val message: String = "Menu is empty"
  }
  
  /** Удалить напиток по индексу. Возвращает Left(MenuError) при ошибке индекса */
  def remove(menu: Menu, index: Int): Either[MenuError, Menu] =
    if (index < 0 || index >= menu.length) Left(IndexOutOfRange(index, menu.length))
    else Right(menu.take(index) ++ menu.drop(index + 1))

  /** Обновить напиток по индексу. Возвращает Left(MenuError) при ошибке индекса */
  def update(menu: Menu, index: Int, newDrink: Drink): Either[MenuError, Menu] =
    if (index < 0 || index >= menu.length) Left(IndexOutOfRange(index, menu.length))
    else {
      val updated = menu.updated(index, newDrink)
      Right(updated)
    }

  /** Получить элемент по индексу */
  def get(menu: Menu, index: Int): Either[MenuError, Drink] =
    if (index < 0 || index >= menu.length) Left(IndexOutOfRange(index, menu.length))
    else Right(menu(index))

  /** Преобразовать меню в индексированный список (индекс, drink) */
  def indexed(menu: Menu): List[(Int, Drink)] =
    menu.zipWithIndex.map(_.swap)

  /** Общая цена меню — делегирует PriceCalculator.total */
  def totalPrice(menu: Menu): Price =
    PriceCalculator.total(menu)

  /** Удобная проверка пустоты с ошибкой */
  def requireNonEmpty(menu: Menu): Either[MenuError, Menu] =
    if (menu.isEmpty) Left(EmptyMenu) else Right(menu)
}
