package service


import io.Console.*
import io._
import model.*
import service.{Menu, PriceCalculator}

import scala.annotation.tailrec

object Logica {
  
  def runProgram(): Unit = {
    val inputs = LazyInput.iterator()

    // Show price list
    showPriceList()

    // Build menu loop (recursive, functional)
    @tailrec
    def buildLoop(currentMenu: List[Drink]): List[Drink] = {
      val kind = chooseDrinkKind(inputs)
      val manufacturer = chooseManufacturer(inputs, kind)
      val additives = chooseAdditives(inputs)
      val drink = createDrink(kind, manufacturer, additives)
      val price = PriceCalculator.price(drink)
      println(s"\nВаше: ${renderDrink(drink)}")
      println(s"Цена напитка: $price")

      val addToMenu = confirmYesNo(inputs, "Добавить напиток в ваше меню?")
      val newMenu = if (addToMenu) Menu.add(currentMenu, drink) else currentMenu
      val continue = confirmYesNo(inputs, "Следующий напиток?")
      if (continue) buildLoop(newMenu) else newMenu
    }

    println("Добро пожаловать!")
    val finalMenu = buildLoop(Menu.empty)
    println("\nПо итогу:")
    renderMenu(finalMenu)
    println("\nБлагодарствуем!")
    
    
    
    
  }
  
  
  
}