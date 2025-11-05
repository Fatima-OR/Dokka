package dev.mobile.tp21

fun main() {
    // Exercice 1 : Voiture
    val voiture = Voiture("Toyota", "Corolla")
    println("Voiture : ${voiture.marque} ${voiture.modele}")
    // Exercice 2 : Animal et Chien
    val animal = Animal("Félix", 3)
    val chien = Chien("Rex", 5, "Berger Allemand")
    println("Animal : ${animal.nom}, âge : ${animal.age}")
    println("Chien : ${chien.nom}, âge : ${chien.age}, race : ${chien.race}")
    // Exercice 3 : Calculatrice
    val calc = Calculatrice()
    try {
        val resultat = calc.diviser(10, 2)
        println("Division : 10 / 2 = $resultat")
    } catch (e: ArithmeticException) {
        println(e.message)
    }
}
