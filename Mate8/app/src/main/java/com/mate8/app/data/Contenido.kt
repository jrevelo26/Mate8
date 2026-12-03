package com.mate8.app.data

import androidx.compose.ui.graphics.Color

/**
 * Contenido educativo de la app, organizado como el libro
 * "Sistema... Matemática 8" (Santillana - Compartir, Ecuador):
 * 6 unidades con enfoque de retos, cada una con sus temas,
 * teoría resumida (redactada de forma original) y tipo de práctica.
 */
enum class TipoPractica {
    ENTEROS, RACIONALES, LOGICA, CONJUNTOS, ALGEBRA, ESTADISTICA, PROBABILIDAD, SOLO_TEORIA
}

data class Tema(
    val id: String,
    val titulo: String,
    val teoria: String,
    val tipo: TipoPractica
)

data class Unidad(
    val id: String,
    val nombre: String,
    val reto: String,
    val color: Color,
    val temas: List<Tema>
)

object Contenido {

    val unidades = listOf(

        // ================= UNIDAD 1 =================
        Unidad(
            id = "u1",
            nombre = "Números enteros y lógica proposicional",
            reto = "Reto: crea tu propio juego utilizando números enteros",
            color = Color(0xFF3F51B5),
            temas = listOf(
                Tema(
                    "u1t1", "Los números enteros",
                    "Los números enteros amplían los naturales con los negativos: Z = {..., −3, −2, −1, 0, 1, 2, 3, ...}. Se usan para temperaturas, deudas, alturas bajo el nivel del mar y saldos.\n\n" +
                            "• Todo entero tiene un opuesto: el opuesto de 7 es −7.\n" +
                            "• El valor absoluto |a| es la distancia de a al cero: |−8| = 8 y |8| = 8.\n\nEjemplo: el opuesto de −15 es 15, y |−15| = 15.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t2", "Orden y recta numérica",
                    "En la recta numérica los enteros se ordenan de menor a mayor de izquierda a derecha. Todo negativo es menor que cualquier positivo.\n\n" +
                            "Ejemplos: −9 < −4 < 0 < 3 < 12. Entre dos negativos, es mayor el que está más cerca del cero: −2 > −10.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t3", "Suma y resta de enteros",
                    "Regla de signos:\n" +
                            "• Signos iguales: suma y conserva el signo. (−5) + (−3) = −8.\n" +
                            "• Signos distintos: resta y toma el signo del mayor absoluto. (−7) + 12 = 5.\n" +
                            "• Restar es sumar el opuesto: a − b = a + (−b). 4 − 9 = 4 + (−9) = −5.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t4", "Multiplicación y división de enteros",
                    "Regla de signos:\n" +
                            "• (+)(+) = +   (−)(−) = +\n" +
                            "• (+)(−) = −   (−)(+) = −\n\n" +
                            "Ejemplos: (−6)(−4) = 24; (−18) ÷ 3 = −6; 5 × (−3) = −15.\nLa división entre cero no existe.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t5", "Potenciación y radicación de enteros",
                    "Potencia: aⁿ = a multiplicado n veces. Con base negativa: exponente par da resultado positivo, impar da negativo.\n\n" +
                            "Ejemplos: (−2)⁴ = 16; (−2)³ = −8; (−3)² = 9.\n" +
                            "Radicación: √36 = 6 porque 6² = 36; √(25/49) = 5/7.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t6", "Operaciones combinadas",
                    "Jerarquía de operaciones:\n" +
                            "1. Signos de agrupación ( ).\n2. Potencias y raíces.\n3. Multiplicación y división (de izquierda a derecha).\n4. Suma y resta.\n\n" +
                            "Ejemplo: 3 + 4 × (6 − 2)² = 3 + 4 × 16 = 3 + 64 = 67.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t7", "Ecuaciones con enteros (propiedad uniforme)",
                    "Una ecuación es una igualdad con una incógnita. La propiedad uniforme dice que puedes sumar, restar, multiplicar o dividir (entre ≠ 0) ambos lados y la igualdad se conserva.\n\n" +
                            "Ejemplo: 2x + 3 = 11 → 2x = 8 → x = 4.",
                    TipoPractica.ENTEROS
                ),
                Tema(
                    "u1t8", "Proposiciones lógicas",
                    "Una proposición es un enunciado que puede ser verdadero (V) o falso (F), pero no ambos. Las proposiciones simples se combinan con conectivos lógicos para formar proposiciones compuestas.\n\n" +
                            "Ejemplos de proposiciones: «Quito es capital de Ecuador» (V); «2 + 2 = 5» (F). No son proposiciones: preguntas, órdenes ni exclamaciones.",
                    TipoPractica.LOGICA
                ),
                Tema(
                    "u1t9", "Conectivos lógicos y tablas de verdad",
                    "Conectivos:\n" +
                            "• Negación ¬p: invierte el valor.\n" +
                            "• Conjunción p ∧ q: es V solo si ambas son V.\n" +
                            "• Disyunción p ∨ q: es F solo si ambas son F.\n" +
                            "• Condicional p → q: es F únicamente cuando p es V y q es F.\n" +
                            "• Bicondicional p ↔ q: es V cuando p y q tienen el mismo valor.\n\n" +
                            "Ejemplo: si p = V y q = F, entonces (p ∧ q) → p = (V ∧ F) → V = F → V = V.",
                    TipoPractica.LOGICA
                )
            )
        ),

        // ================= UNIDAD 2 =================
        Unidad(
            id = "u2",
            nombre = "Números racionales",
            reto = "Reto: fabrica tu propio producto mezclando cantidades adecuadas de ingredientes",
            color = Color(0xFF00897B),
            temas = listOf(
                Tema(
                    "u2t1", "Los números racionales",
                    "Un número racional es todo número que se escribe como fracción a/b, con a y b enteros y b ≠ 0. El conjunto Q incluye a los enteros (b = 1) y a los decimales exactos o periódicos.\n\n" +
                            "Ejemplos: 3/4; −5/2; 7 = 7/1; 0,25 = 1/4.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t2", "Orden y equivalencia de racionales",
                    "Dos fracciones son equivalentes si representan la misma cantidad: a/b = c/d cuando a·d = b·c. Para ordenar, conviene igualar denominadores (mcm).\n\n" +
                            "Ejemplos: 2/3 = 4/6 = 6/9 porque 2·6 = 3·4. Como 3/6 < 4/6, entonces 1/2 < 2/3.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t3", "Simplificación de fracciones",
                    "Simplificar es dividir numerador y denominador entre su máximo común divisor (mcd) hasta obtener la fracción irreducible.\n\n" +
                            "Ejemplo: 12/18 → mcd(12, 18) = 6 → 12/18 = 2/3.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t4", "Fracción y decimal",
                    "Para pasar de fracción a decimal, divide: 3/4 = 0,75. Para pasar de decimal a fracción, usa potencias de 10 según las cifras decimales.\n\n" +
                            "Ejemplo: 0,6 = 6/10 = 3/5;  1,25 = 125/100 = 5/4.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t5", "Suma y resta de racionales",
                    "Con el mismo denominador: opera los numeradores. Con distinto denominador: busca el mcm, convierte cada fracción y opera.\n\n" +
                            "Ejemplo: 1/2 + 1/3 = 3/6 + 2/6 = 5/6.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t6", "Multiplicación y división de racionales",
                    "Multiplicación: numerador por numerador y denominador por denominador.\nDivisión: multiplica por el recíproco del divisor (a/b ÷ c/d = a/b · d/c).\n\n" +
                            "Ejemplos: 2/3 · 4/5 = 8/15.  2/3 ÷ 4/5 = 2/3 · 5/4 = 10/12 = 5/6.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t7", "Potenciación de racionales",
                    "(a/b)ⁿ = aⁿ/bⁿ. Eleva numerador y denominador al mismo exponente y simplifica si es posible.\n\n" +
                            "Ejemplos: (2/3)² = 4/9;  (−1/2)³ = −1/8.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u2t8", "El plano cartesiano",
                    "El plano cartesiano se forma con dos rectas perpendiculares: el eje X (horizontal) y el eje Y (vertical). Cada punto se ubica con un par ordenado (x, y): primero la horizontal, luego la vertical.\n\n" +
                            "Ejemplo: el punto A(3, −2) está 3 unidades a la derecha y 2 hacia abajo del origen. Los ejes dividen al plano en cuatro cuadrantes.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u2t9", "Operaciones combinadas con decimales",
                    "Aplica la misma jerarquía de operaciones con números decimales; convierte fracciones a decimal (o al revés) cuando facilita el cálculo.\n\n" +
                            "Ejemplo: 0,5 + 1/2 · 0,25 = 0,5 + 0,125 = 0,625.",
                    TipoPractica.RACIONALES
                )
            )
        ),

        // ================= UNIDAD 3 =================
        Unidad(
            id = "u3",
            nombre = "Racionales en el bricolaje y conjuntos",
            reto = "Reto: ¿cómo aplico el bricolaje en mis creaciones?",
            color = Color(0xFFF4511E),
            temas = listOf(
                Tema(
                    "u3t1", "Suma y resta con igual denominador",
                    "En el bricolaje se suman medidas de materiales (madera, listones, cinta). Con igual denominador, suma o resta solo los numeradores y conserva el denominador.\n\n" +
                            "Ejemplo: 3/7 + 2/7 = 5/7 de metro.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u3t2", "Suma y resta con distinto denominador",
                    "Busca el mcm de los denominadores, convierte cada fracción a fracción equivalente y luego opera.\n\n" +
                            "Ejemplo: 1/2 + 1/3: mcm(2,3) = 6 → 3/6 + 2/6 = 5/6.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u3t3", "Multiplicación y división en el bricolaje",
                    "Multiplicación directa; división como multiplicación por el recíproco. Simplifica antes de multiplicar para trabajar con números más pequeños.\n\n" +
                            "Ejemplo: 4/5 · 10/12 = 40/60 = 2/3.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u3t4", "Potenciación y radicación de racionales",
                    "(a/b)ⁿ = aⁿ/bⁿ y √(a/b) = √a/√b cuando las raíces son exactas.\n\n" +
                            "Ejemplos: (3/4)² = 9/16;  √(49/81) = 7/9.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u3t5", "Operaciones combinadas con racionales",
                    "Respeta la jerarquía: primero paréntesis y potencias, luego multiplicación y división, y al final sumas y restas. Trabaja paso a paso y simplifica al final.\n\n" +
                            "Ejemplo: 1/2 + 3/4 · 2/3 = 1/2 + 6/12 = 1/2 + 1/2 = 1.",
                    TipoPractica.RACIONALES
                ),
                Tema(
                    "u3t6", "Determinación de conjuntos",
                    "Un conjunto es una colección de elementos bien definidos. Puede determinarse:\n" +
                            "• Por extensión: se nombran los elementos: A = {2, 4, 6, 8}.\n" +
                            "• Por comprensión: se da una propiedad: A = {x | x es par y x < 10}.\n" +
                            "El símbolo ∈ indica pertenencia: 4 ∈ A;  5 ∉ A.",
                    TipoPractica.CONJUNTOS
                ),
                Tema(
                    "u3t7", "Clasificación y representación de conjuntos",
                    "Según su número de elementos: finitos (A = {1, 2, 3}), infinitos (los múltiplos de 3) y el conjunto vacío ∅ (sin elementos). Se representan con diagramas de Venn: rectángulo para el universo U y óvalos para cada conjunto.",
                    TipoPractica.CONJUNTOS
                ),
                Tema(
                    "u3t8", "Unión, intersección y diferencia",
                    "• Unión A ∪ B: elementos que están en A, en B o en ambos.\n" +
                            "• Intersección A ∩ B: elementos comunes a ambos.\n" +
                            "• Diferencia A − B: elementos de A que NO están en B.\n\n" +
                            "Ejemplo: A = {1,2,3,4}, B = {3,4,5} → A∪B = {1,2,3,4,5}; A∩B = {3,4}; A−B = {1,2}.",
                    TipoPractica.CONJUNTOS
                ),
                Tema(
                    "u3t9", "Complemento y diferencia simétrica",
                    "• Complemento A′ = U − A: todo lo que falta a A en el universo.\n" +
                            "• Diferencia simétrica A △ B = (A − B) ∪ (B − A): lo que tienen de distinto.\n\n" +
                            "Ejemplo: U = {1,...,6}, A = {1,2,3} → A′ = {4,5,6}. Si B = {3,4}, A △ B = {1,2,4}.",
                    TipoPractica.CONJUNTOS
                ),
                Tema(
                    "u3t10", "Cardinalidad e inclusión",
                    "La cardinalidad n(A) es el número de elementos del conjunto. A es subconjunto de B (A ⊆ B) si todo elemento de A pertenece a B.\n\n" +
                            "Ejemplo: A = {2, 4} y B = {1, 2, 3, 4} → n(A) = 2 y A ⊆ B.",
                    TipoPractica.CONJUNTOS
                )
            )
        ),

        // ================= UNIDAD 4 =================
        Unidad(
            id = "u4",
            nombre = "Expresiones algebraicas",
            reto = "Reto: ¿de qué manera puedes medir tu capacidad pulmonar?",
            color = Color(0xFF8E24AA),
            temas = listOf(
                Tema(
                    "u4t1", "Lenguaje algebraico",
                    "El lenguaje algebraico traduce situaciones del lenguaje común a expresiones con letras (variables) y números.\n\n" +
                            "Ejemplos: «el doble de un número» = 2n; «tres años menor que x» = x − 3; área del rectángulo = b·h.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u4t2", "Expresiones algebraicas y términos semejantes",
                    "Una expresión algebraica es una combinación de números, letras y operaciones. Cada término tiene coeficiente y parte literal. Términos semejantes tienen la misma parte literal y se reducen sumando coeficientes.\n\n" +
                            "Ejemplo: 3x + 5x = 8x;  2x² + 3x no se pueden reducir.",
                    TipoPractica.ALGEBRA
                ),
                Tema(
                    "u4t3", "Monomios: suma y resta",
                    "Un monomio es un solo término: coeficiente, parte literal y grado (exponente). Solo se suman o restan monomios semejantes.\n\n" +
                            "Ejemplo: 7x² − 3x² = 4x².",
                    TipoPractica.ALGEBRA
                ),
                Tema(
                    "u4t4", "Monomios: multiplicación y división",
                    "Multiplicación: multiplica coeficientes y suma exponentes de la misma base.\nDivisión: divide coeficientes y resta exponentes.\n\n" +
                            "Ejemplos: (3x²)(4x³) = 12x⁵;  (12x⁶) ÷ (3x²) = 4x⁴.",
                    TipoPractica.ALGEBRA
                ),
                Tema(
                    "u4t5", "Multiplicación de polinomio por monomio",
                    "Distribuye el monomio a cada término del polinomio.\n\n" +
                            "Ejemplo: 2x(3x + 4) = 6x² + 8x.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u4t6", "Suma y resta de polinomios",
                    "Agrupa los términos semejantes y reduce. Un método ordenado es escribir los polinomios en columnas con términos semejantes alineados.\n\n" +
                            "Ejemplo: (3x² + 2x − 1) + (x² − 4x + 5) = 4x² − 2x + 4.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u4t7", "Multiplicación de polinomios",
                    "Multiplica cada término de un polinomio por cada término del otro y luego reduce términos semejantes.\n\n" +
                            "Ejemplo: (x + 2)(x + 3) = x² + 3x + 2x + 6 = x² + 5x + 6.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u4t8", "División entre monomios",
                    "Divide cada término del polinomio entre el monomio divisor: coeficientes entre coeficientes y exponentes restando.\n\n" +
                            "Ejemplo: (8x³ + 4x²) ÷ 2x = 4x² + 2x.",
                    TipoPractica.ALGEBRA
                )
            )
        ),

        // ================= UNIDAD 5 =================
        Unidad(
            id = "u5",
            nombre = "Geometría: triángulos, congruencia y semejanza",
            reto = "Reto: ¿cómo construir un mapa de tu barrio?",
            color = Color(0xFFFB8C00),
            temas = listOf(
                Tema(
                    "u5t1", "Los triángulos y su clasificación",
                    "Por sus lados: equilátero (3 iguales), isósceles (2 iguales) y escaleno (ninguno igual).\nPor sus ángulos: acutángulo (todos < 90°), rectángulo (un ángulo de 90°) y obtusángulo (un ángulo > 90°).",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t2", "Propiedades de los triángulos",
                    "• La suma de los ángulos internos es 180°.\n" +
                            "• Todo lado es menor que la suma de los otros dos (desigualdad triangular).\n" +
                            "• Ángulo externo = suma de los dos internos no adyacentes.\n\n" +
                            "Ejemplo: si dos ángulos miden 50° y 60°, el tercero mide 180° − 110° = 70°.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t3", "Mediatriz y bisectriz",
                    "• Mediatriz: recta perpendicular a un segmento por su punto medio; sus puntos equidistan de los extremos. Las tres se cortan en el circuncentro.\n" +
                            "• Bisectriz: recta que divide un ángulo en dos iguales; sus puntos equidistan de los lados. Se cortan en el incentro.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t4", "Alturas y medianas",
                    "• Altura: perpendicular desde un vértice al lado opuesto; se cortan en el ortocentro.\n" +
                            "• Mediana: une un vértice con el punto medio del lado opuesto; se cortan en el baricentro, que está a 2/3 de cada vértice.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t5", "Triángulos congruentes",
                    "Dos triángulos son congruentes si tienen la misma forma y tamaño. Criterios: LLL (tres lados), LAL (dos lados y el ángulo entre ellos) y ALA (dos ángulos y el lado entre ellos).",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t6", "Polígonos congruentes",
                    "Dos polígonos son congruentes cuando sus lados y ángulos correspondientes son iguales; se puede superponer uno sobre otro mediante movimientos rígidos (traslación, rotación, reflexión).",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t7", "Razón y proporción",
                    "Razón: comparación de dos cantidades a/b. Proporción: igualdad de dos razones: a/b = c/d. En toda proporción, el producto de extremos es igual al producto de medios: a·d = b·c.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t8", "Teorema de Tales",
                    "Si varias rectas paralelas cortan a dos transversales, los segmentos correspondientes son proporcionales: a/b = c/d.\n\nAplicación: medir alturas inaccesibles (sombras, mapas). Ejemplo: si a/b = 2/3 y a = 4, entonces b = 6.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t9", "Semejanza de triángulos",
                    "Dos triángulos son semejantes si sus ángulos son iguales y sus lados proporcionales (razón de semejanza k). Criterios: AA (dos ángulos iguales), LAL y LLL con proporcionalidad.\n\nEn los mapas, la escala es una razón de semejanza: 1:1000.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u5t10", "Transformaciones en el plano",
                    "• Traslación: (x, y) → (x + a, y + b).\n" +
                            "• Reflexión: respecto al eje X cambia el signo de y; respecto al eje Y cambia el signo de x.\n" +
                            "• Rotación: giro alrededor de un punto (típicamente 90°, 180°).\nEstas isometrías conservan forma y tamaño.",
                    TipoPractica.SOLO_TEORIA
                )
            )
        ),

        // ================= UNIDAD 6 =================
        Unidad(
            id = "u6",
            nombre = "Estadística y probabilidad",
            reto = "Reto: ¿cómo se sabe que los medicamentos son efectivos?",
            color = Color(0xFF43A047),
            temas = listOf(
                Tema(
                    "u6t1", "Población, muestra y variable",
                    "En una investigación estadística: la población es el conjunto total de individuos; la muestra es la parte que se observa; la variable es la característica que se mide (cualitativa: color, o cuantitativa: estatura).\n\n" +
                            "Ejemplo: para probar un medicamento, la población serían todos los pacientes y la muestra el grupo del ensayo clínico.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u6t2", "Tipos de muestreo",
                    "• Aleatorio simple: todos tienen la misma probabilidad.\n" +
                            "• Sistemático: se elige cada k individuos.\n" +
                            "• Estratificado: la población se divide en estratos y se muestrea cada uno.\n" +
                            "• Por conglomerados: se toman grupos (conglomerados) completos.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u6t3", "Tablas de distribución de frecuencias",
                    "• Frecuencia absoluta (fi): veces que aparece cada dato.\n" +
                            "• Frecuencia relativa (hi): hi = fi/n.\n" +
                            "• Frecuencia acumulada (Fi): suma de las absolutas hasta esa fila.\n\n" +
                            "Ejemplo: en {2, 3, 3, 5}: f(3) = 2, h(3) = 2/4 = 0,5.",
                    TipoPractica.ESTADISTICA
                ),
                Tema(
                    "u6t4", "Gráficos estadísticos",
                    "• Diagrama de barras: para variables cualitativas o discretas.\n" +
                            "• Diagrama circular: sectores proporcionales al porcentaje.\n" +
                            "• Pictograma: dibujos que representan frecuencias.\nElegir el gráfico correcto ayuda a comunicar los resultados.",
                    TipoPractica.SOLO_TEORIA
                ),
                Tema(
                    "u6t5", "Media aritmética",
                    "La media es el promedio: suma todos los datos y divide entre el número de datos: x̄ = Σx / n.\n\n" +
                            "Ejemplo: para 4, 6, 8, 10 → x̄ = 28/4 = 7.",
                    TipoPractica.ESTADISTICA
                ),
                Tema(
                    "u6t6", "Mediana",
                    "Ordena los datos de menor a mayor: si hay cantidad impar, la mediana es el valor central; si es par, es el promedio de los dos centrales.\n\n" +
                            "Ejemplos: {2, 3, 7} → 3.  {2, 3, 7, 10} → (3+7)/2 = 5.",
                    TipoPractica.ESTADISTICA
                ),
                Tema(
                    "u6t7", "La moda",
                    "La moda es el dato con mayor frecuencia (el que más se repite). Un conjunto puede tener varias modas o ninguna.\n\n" +
                            "Ejemplo: en {2, 3, 3, 5, 3, 8} la moda es 3.",
                    TipoPractica.ESTADISTICA
                ),
                Tema(
                    "u6t8", "Experimentos aleatorios y espacio muestral",
                    "Un experimento aleatorio es aquel cuyo resultado no se puede predecir con certeza (lanzar un dado). El espacio muestral E es el conjunto de resultados posibles: para un dado, E = {1, 2, 3, 4, 5, 6}. Un evento es un subconjunto de E (por ejemplo, «sacar número par» = {2, 4, 6}).",
                    TipoPractica.PROBABILIDAD
                ),
                Tema(
                    "u6t9", "Técnicas de conteo",
                    "Principio de multiplicación: si una tarea tiene m formas y otra n formas, hay m·n resultados.\n" +
                            "• Permutaciones: n! (el orden importa).\n" +
                            "• Combinaciones: C(n,k) = n!/(k!(n−k)!) (el orden no importa).\n\n" +
                            "Ejemplos: ordenar 4 libros: 4! = 24. Elegir 2 de 5 personas: C(5,2) = 10.",
                    TipoPractica.PROBABILIDAD
                ),
                Tema(
                    "u6t10", "Probabilidad y regla de Laplace",
                    "Si todos los resultados son equiprobables: P(A) = casos favorables / casos posibles.\nSiempre 0 ≤ P(A) ≤ 1, y P(A′) = 1 − P(A).\n\n" +
                            "Ejemplo: P(número par en un dado) = 3/6 = 1/2.",
                    TipoPractica.PROBABILIDAD
                )
            )
        )
    )

    fun unidad(id: String): Unidad? = unidades.find { it.id == id }

    fun buscarTema(uid: String, tid: String): Tema? =
        unidad(uid)?.temas?.find { it.id == tid }

    fun nombreTipo(tipo: TipoPractica): String = when (tipo) {
        TipoPractica.ENTEROS -> "Aritmética"
        TipoPractica.RACIONALES -> "Fracciones"
        TipoPractica.LOGICA -> "Lógica"
        TipoPractica.CONJUNTOS -> "Conjuntos"
        TipoPractica.ALGEBRA -> "Álgebra"
        TipoPractica.ESTADISTICA -> "Estadística"
        TipoPractica.PROBABILIDAD -> "Probabilidad"
        TipoPractica.SOLO_TEORIA -> "Teoría"
    }
}
