package com.mate8.app.data

import kotlin.math.abs
import kotlin.random.Random

/**
 * Motor de práctica: genera ejercicios aleatorios con solución
 * y verificador para cada tipo de práctica del temario.
 */
object Ejercicios {

    data class Ejercicio(
        val pregunta: String,
        val solucion: String,
        val ayuda: String,
        val esCorrecto: (String) -> Boolean
    )

    fun generar(tipo: TipoPractica, cantidad: Int): List<Ejercicio> =
        (1..cantidad).map { uno(tipo) }

    private fun uno(tipo: TipoPractica): Ejercicio = when (tipo) {
        TipoPractica.ENTEROS -> enteros()
        TipoPractica.RACIONALES -> racionales()
        TipoPractica.LOGICA -> logica()
        TipoPractica.CONJUNTOS -> conjuntos()
        TipoPractica.ALGEBRA -> algebra()
        TipoPractica.ESTADISTICA -> estadistica()
        TipoPractica.PROBABILIDAD -> probabilidad()
        TipoPractica.SOLO_TEORIA -> Ejercicio("Este tema no tiene ejercicios interactivos.", "", "", { false })
    }

    // ---------- Utilidades ----------

    private fun mcd(a: Long, b: Long): Long = if (b == 0L) abs(a) else mcd(b, a % b)

    private fun parseNumero(s: String): Double? =
        s.trim().replace(",", ".").toDoubleOrNull()

    /** Acepta "3/4", "0.75" o "6/8" (compara el valor numérico). */
    private fun parseFraccion(s: String): Double? {
        val t = s.trim().replace(" ", "")
        val partes = t.split("/")
        return when (partes.size) {
            1 -> partes[0].toDoubleOrNull()
            2 -> {
                val n = partes[0].toDoubleOrNull()
                val d = partes[1].toDoubleOrNull()
                if (n != null && d != null && d != 0.0) n / d else null
            }
            else -> null
        }
    }

    private fun iguales(a: Double, b: Double) = abs(a - b) < 1e-6

    private fun fmtConjunto(c: Collection<Int>): String =
        if (c.isEmpty()) "{}" else c.sorted().joinToString(", ")

    private fun normalizaConjunto(s: String): String {
        val t = s.trim().lowercase()
        if (t in listOf("", "{}", "∅", "vacio", "vacío")) return "{}"
        return t.replace("{", "").replace("}", "").split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .sorted()
            .joinToString(", ")
    }

    /** Formatea un monomio en una variable x: 6x^2, 3x, x, x^3. */
    private fun fmtMono(coef: Int, exp: Int): String = when {
        exp == 0 -> "$coef"
        exp == 1 -> if (coef == 1) "x" else if (coef == -1) "−x" else "${coef}x"
        coef == 1 -> "x^$exp"
        coef == -1 -> "−x^$exp"
        else -> "${coef}x^$exp"
    }

    private fun parseMono(s: String): Pair<Int, Int>? {
        val m = Regex("""^\s*(-?\d*)\s*x(?:\s*\^\s*(\d+))?\s*$""").matchEntire(s.trim())
            ?: return null
        val cStr = m.groupValues[1]
        val coef = when {
            cStr.isEmpty() || cStr == "+" -> 1
            cStr == "-" -> -1
            else -> cStr.toIntOrNull() ?: return null
        }
        val exp = m.groupValues[2].ifEmpty { "1" }.toIntOrNull() ?: return null
        return coef to exp
    }

    // ---------- Generadores ----------

    private fun enteros(): Ejercicio {
        val a = Random.nextInt(-20, 21)
        val b = Random.nextInt(-20, 21)
        return when (Random.nextInt(4)) {
            0 -> Ejercicio(
                "Calcula:  ($a) + ($b)",
                "${a + b}",
                "Signos iguales: suma y conserva el signo. Signos distintos: resta y toma el signo del mayor absoluto.",
                { r -> parseNumero(r)?.let { iguales(it, (a + b).toDouble()) } == true }
            )
            1 -> Ejercicio(
                "Calcula:  ($a) − ($b)",
                "${a - b}",
                "Restar es sumar el opuesto: a − b = a + (−b).",
                { r -> parseNumero(r)?.let { iguales(it, (a - b).toDouble()) } == true }
            )
            2 -> Ejercicio(
                "Calcula:  ($a) × ($b)",
                "${a * b}",
                "Signos iguales dan positivo; signos distintos dan negativo.",
                { r -> parseNumero(r)?.let { iguales(it, (a * b).toDouble()) } == true }
            )
            else -> {
                val d = listOf(-4, -3, -2, -1, 1, 2, 3, 4).random()
                val c = d * Random.nextInt(-6, 7)
                Ejercicio(
                    "Calcula:  ($c) ÷ ($d)",
                    "${c / d}",
                    "División exacta: cociente × divisor = dividendo. Respeta la regla de signos.",
                    { r -> parseNumero(r)?.let { iguales(it, (c / d).toDouble()) } == true }
                )
            }
        }
    }

    private fun fracEj(txt: String, n0: Long, d0: Long): Ejercicio {
        val m = mcd(n0, d0)
        val n = n0 / m
        val d = d0 / m
        val sol = if (d == 1L) "$n" else "$n/$d"
        return Ejercicio(
            "$txt = ?\n(Responde como fracción n/d)",
            sol,
            "Suma/resta: usa el mcm. Multiplicación: directa. División: multiplica en cruz. Simplifica al final.",
            { r -> parseFraccion(r)?.let { iguales(it, n.toDouble() / d) } == true }
        )
    }

    private fun racionales(): Ejercicio {
        val a = Random.nextInt(1, 10)
        val b = Random.nextInt(2, 10)
        val c = Random.nextInt(1, 10)
        val d = Random.nextInt(2, 10)
        return when (Random.nextInt(5)) {
            0 -> fracEj("($a/$b) + ($c/$d)", a.toLong() * d + c.toLong() * b, b.toLong() * d)
            1 -> fracEj("($a/$b) − ($c/$d)", a.toLong() * d - c.toLong() * b, b.toLong() * d)
            2 -> fracEj("($a/$b) × ($c/$d)", a.toLong() * c, b.toLong() * d)
            3 -> fracEj("($a/$b) ÷ ($c/$d)", a.toLong() * d, b.toLong() * c)
        else -> fracEj("($a/$b)^2", a.toLong() * a, b.toLong() * b)
        }
    }

    private fun vf(v: Boolean) = if (v) "V" else "F"

    private fun logica(): Ejercicio {
        val p = Random.nextBoolean()
        val q = Random.nextBoolean()
        val ops = listOf(
            Triple("p ∧ q", p && q, "Conjunción: es V solo cuando p y q son ambas V."),
            Triple("p ∨ q", p || q, "Disyunción: es F solo cuando ambas son F."),
            Triple("¬p ∨ q", !p || q, "Niega primero p; luego aplica la disyunción."),
            Triple("p → q", !p || q, "Condicional: es F únicamente cuando p es V y q es F."),
            Triple("p ↔ q", p == q, "Bicondicional: es V cuando p y q tienen el mismo valor."),
            Triple("¬(p ∧ q)", !(p && q), "Niega el resultado de la conjunción (ley de De Morgan)."),
            Triple("(p → q) ∧ ¬q", (!p || q) && !q, "Evalúa primero el paréntesis y luego la conjunción.")
        )
        val (txt, res, ayuda) = ops.random()
        return Ejercicio(
            "Si p = ${vf(p)} y q = ${vf(q)}, ¿cuál es el valor de:  $txt ?\n(Responde V o F)",
            vf(res),
            ayuda,
            { r -> r.trim().uppercase() == vf(res) }
        )
    }

    private fun conjuntos(): Ejercicio {
        val u = (1..8).toList()
        val a = u.shuffled().take(Random.nextInt(2, 5)).sorted()
        val b = u.shuffled().take(Random.nextInt(2, 5)).sorted()
        val base = "U = {${u.joinToString(", ")}}\nA = {${a.joinToString(", ")}}\nB = {${b.joinToString(", ")}}\n"
        return when (Random.nextInt(4)) {
            0 -> conjEj(base, "A ∪ B", a.union(b),
                "La unión reúne todos los elementos que están en A, en B o en ambos (sin repetir).")
            1 -> conjEj(base, "A ∩ B", a.intersect(b),
                "La intersección contiene solo los elementos comunes a A y B.")
            2 -> conjEj(base, "A − B", a.filter { it !in b },
                "La diferencia contiene los elementos de A que NO están en B.")
            else -> Ejercicio(
                "U = {${u.joinToString(", ")}}\nA = {${a.joinToString(", ")}}\nCalcula el complemento de A (A′).\n(Responde como 1, 2, 3 o {} si es vacío)",
                fmtConjunto(u.filter { it !in a }),
                "El complemento A′ = U − A: todos los elementos del universo que NO están en A.",
                { r -> normalizaConjunto(r) == fmtConjunto(u.filter { it !in a }) }
            )
        }
    }

    private fun conjEj(base: String, oper: String, res: Collection<Int>, ayuda: String): Ejercicio {
        val sol = fmtConjunto(res)
        return Ejercicio(
            "${base}Calcula $oper.\n(Responde como 1, 2, 3 o {} si es vacío)",
            sol, ayuda,
            { r -> normalizaConjunto(r) == sol }
        )
    }

    private fun algebra(): Ejercicio = when (Random.nextInt(3)) {
        0 -> {
            val c1 = Random.nextInt(2, 10)
            val c2 = Random.nextInt(2, 10)
            val e = Random.nextInt(1, 5)
            Ejercicio(
                "Reduce:  ${fmtMono(c1, e)} + ${fmtMono(c2, e)}",
                fmtMono(c1 + c2, e),
                "Términos semejantes: suma los coeficientes; la parte literal no cambia.",
                { r -> parseMono(r) == (c1 + c2) to e }
            )
        }
        1 -> {
            val c1 = Random.nextInt(2, 10)
            val c2 = Random.nextInt(2, 10)
            val e1 = Random.nextInt(1, 5)
            val e2 = Random.nextInt(1, 5)
            Ejercicio(
                "Multiplica:  (${fmtMono(c1, e1)})(${fmtMono(c2, e2)})",
                fmtMono(c1 * c2, e1 + e2),
                "Multiplica los coeficientes y suma los exponentes de la misma base.",
                { r -> parseMono(r) == (c1 * c2) to (e1 + e2) }
            )
        }
        else -> {
            val c2 = Random.nextInt(1, 6)
            val k = Random.nextInt(1, 6)
            val e2 = Random.nextInt(0, 4)
            val de = Random.nextInt(1, 4)
            Ejercicio(
                "Divide:  (${fmtMono(c2 * k, e2 + de)}) ÷ (${fmtMono(c2, e2)})",
                fmtMono(k, de),
                "Divide los coeficientes y resta los exponentes de la misma base.",
                { r -> parseMono(r) == k to de }
            )
        }
    }

    private fun estadistica(): Ejercicio = when (Random.nextInt(3)) {
        0 -> {
            val datos = List(6) { Random.nextInt(1, 21) }
            val media = datos.sum() / 6.0
            Ejercicio(
                "Datos: ${datos.joinToString(", ")}\nCalcula la media aritmética (2 decimales).",
                String.format("%.2f", media),
                "Media = suma de los datos ÷ número de datos.",
                { r -> parseNumero(r)?.let { abs(it - media) < 0.011 } == true }
            )
        }
        1 -> {
            val datos = List(7) { Random.nextInt(1, 30) }.sorted()
            val med = datos[3]
            Ejercicio(
                "Datos: ${datos.joinToString(", ")}\nCalcula la mediana.",
                "$med",
                "Ordena los datos; la mediana es el valor central (3 datos a cada lado).",
                { r -> parseNumero(r)?.let { iguales(it, med.toDouble()) } == true }
            )
        }
        else -> {
            val moda = Random.nextInt(2, 10)
            val otros = (1..5).map { Random.nextInt(11, 31) }.distinct()
            val datos = (otros + listOf(moda, moda, moda)).shuffled()
            Ejercicio(
                "Datos: ${datos.joinToString(", ")}\nCalcula la moda.",
                "$moda",
                "La moda es el dato que más se repite.",
                { r -> parseNumero(r)?.let { iguales(it, moda.toDouble()) } == true }
            )
        }
    }

    private fun factorial(n: Int): Long = (1..n).fold(1L) { acc, i -> acc * i }

    private fun comb(n: Int, k: Int): Long = factorial(n) / (factorial(k) * factorial(n - k))

    private fun probabilidad(): Ejercicio = when (Random.nextInt(3)) {
        0 -> {
            val n = Random.nextInt(6, 13)
            val k = Random.nextInt(1, n)
            val m = mcd(k.toLong(), n.toLong())
            Ejercicio(
                "Una bolsa tiene $n bolas; $k son rojas. Se extrae una al azar. ¿Cuál es la probabilidad de que sea roja?\n(Responde como fracción)",
                "${k / m}/${n / m}",
                "Regla de Laplace: P = casos favorables / casos posibles.",
                { r -> parseFraccion(r)?.let { iguales(it, k.toDouble() / n) } == true }
            )
        }
        1 -> {
            val n = Random.nextInt(5, 9)
            val k = Random.nextInt(2, n - 1)
            Ejercicio(
                "¿De cuántas formas se puede elegir un grupo de $k personas entre $n?",
                "${comb(n, k)}",
                "Son combinaciones: C(n,k) = n! / (k!(n−k)!). El orden NO importa.",
                { r -> parseNumero(r)?.let { iguales(it, comb(n, k).toDouble()) } == true }
            )
        }
        else -> {
            val n = Random.nextInt(3, 7)
            Ejercicio(
                "¿De cuántas formas distintas se pueden ordenar $n libros en un estante?",
                "${factorial(n)}",
                "Son permutaciones: n! = n × (n−1) × ... × 1. El orden SÍ importa.",
                { r -> parseNumero(r)?.let { iguales(it, factorial(n).toDouble()) } == true }
            )
        }
    }
}
