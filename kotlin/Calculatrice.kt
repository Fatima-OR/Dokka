package dev.mobile.tp21

/**
 * Classe permettant de réaliser des opérations mathématiques simples.
 */
class Calculatrice {

    /**
     * Effectue la division de deux entiers.
     *
     * @param a Le dividende.
     * @param b Le diviseur.
     * @return Le résultat de la division sous forme de Double.
     * @throws ArithmeticException Si le diviseur est égal à zéro.
     * @see kotlin.math.abs Pour obtenir la valeur absolue du résultat si nécessaire.
     *
     * @sample Exemple d'utilisation :
     * val calc = Calculatrice()
     * val resultat = calc.diviser(10, 2) // retourne 5.0
     */
    fun diviser(a: Int, b: Int): Double {
        if (b == 0) throw ArithmeticException("Division par zéro impossible")
        return a.toDouble() / b
    }
}
