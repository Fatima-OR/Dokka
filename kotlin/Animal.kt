package dev.mobile.tp21

/**
 * Représente un animal générique.
 *
 * @property nom Le nom de l'animal.
 * @property age L'âge de l'animal en années.
 * @constructor Crée un animal avec un nom et un âge.
 */
open class Animal(val nom: String, val age: Int)

/**
 * Représente un chien, qui est un type spécifique d'animal.
 *
 * @property race La race du chien.
 * @constructor Crée un chien avec un nom, un âge et une race.
 * @see Animal
 */
class Chien(nom: String, age: Int, val race: String) : Animal(nom, age)
