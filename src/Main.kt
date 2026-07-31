/**
 * TUTORIAL: CONTROL DE FLUJO EN KOTLIN
 * Temas: if/when (decisiones), Smart Cast, rangos y bucles.
 */

// main() es el punto de entrada: TODO programa Kotlin empieza a ejecutarse aqui.
fun main() {
    imprimirTitulo("CONTROL DE FLUJO EN KOTLIN")

    // Llamamos a cada demostracion en orden. Asi el codigo queda organizado
    // y cada tema vive en su propia funcion.
    demoIfExpresion()
    demoWhen()
    demoSmartCast()
    demoBucles()
    proyectoIntegrador()
}

// Funcion reutilizable: recibe un texto (String) e imprime un titulo con marco.
// La usamos en cada seccion para no repetir el mismo println muchas veces.
fun imprimirTitulo(texto: String) {
    println("\n==========================================") // \n = salto de linea
    println("  $texto")   // $texto inserta el valor de la variable dentro del string
    println("==========================================")
}

/* ================================================================
   1. IF COMO EXPRESION
   En Kotlin el 'if' no solo decide: DEVUELVE un valor que podemos
   guardar en una variable. En otros lenguajes esto no se puede.
   ================================================================ */
fun demoIfExpresion() {
    imprimirTitulo("1. if como expresion")

    val edad = 20   // 'val' = variable de solo lectura (no cambia)

    // El resultado del bloque if/else se asigna DIRECTO a 'mensaje'.
    // Si la condicion es verdadera devuelve el primer texto; si no, el del else.
    val mensaje = if (edad >= 18) {
        "Acceso concedido (mayor de edad)"
    } else {
        "Acceso denegado (menor de edad)"
    }

    println("Edad: $edad -> $mensaje")

    // Version corta en una linea. Equivale al operador ternario (condicion ? a : b)
    // de otros lenguajes. Aqui devuelve 7 porque 7 > 3 es verdadero.
    val mayor = if (7 > 3) 7 else 3
    println("El mayor entre 7 y 3 es: $mayor")
}

/* ================================================================
   2. WHEN (el "menu" de opciones)
   Reemplaza cadenas largas de if/else if. Mas limpio y legible.
   ================================================================ */
fun demoWhen() {
    imprimirTitulo("2. when para multiples opciones")

    val opcionMenu = 2

    // when CON argumento: compara 'opcionMenu' contra cada valor (1, 2, 3...).
    // La flecha -> indica que se devuelve si coincide. Tambien es una expresion.
    val accion = when (opcionMenu) {
        1 -> "Ver saldo actual"
        2 -> "Registrar nuevo ingreso"
        3 -> "Retirar dinero"
        else -> "Opcion no valida"   // 'else' es obligatorio cuando when devuelve valor
    }

    println("Opcion $opcionMenu -> $accion")

    val nota = 8

    // when SIN argumento: funciona como lista de condiciones (como if/else if).
    // Evalua cada condicion de arriba a abajo y usa la primera verdadera.
    val estado = when {
        nota >= 6 -> "Aprobado"
        else -> "Reprobado"
    }
    println("Nota $nota -> $estado")
}

/* ================================================================
   3. SMART CAST
   Al comprobar el tipo con 'is', Kotlin convierte el objeto a ese
   tipo automaticamente dentro del bloque. No hay que castear a mano.
   ================================================================ */
fun demoSmartCast() {
    imprimirTitulo("3. Smart Cast con is")

    // 'Any' es el tipo padre de todo en Kotlin (como Object en Java).
    // Esta lista mezcla texto, entero, decimal y booleano.
    val datos: List<Any> = listOf("Hola mundo", 42, 3.5, true)

    // Recorremos cada elemento de la lista con un for.
    for (dato in datos) {
        when (dato) {
            // Tras comprobar 'is String', Kotlin YA trata 'dato' como String:
            // por eso podemos usar .length sin convertirlo manualmente.
            is String -> println("Texto de ${dato.length} caracteres: \"$dato\"")
            // Aqui 'dato' ya es Int, asi que podemos multiplicarlo.
            is Int   -> println("Entero. Su doble es ${dato * 2}")
            // Aqui 'dato' ya es Double, lo redondeamos.
            is Double -> println("Decimal redondeado: ${Math.round(dato)}")
            // Cualquier otro tipo (como el booleano true) cae aqui.
            else      -> println("Otro tipo de dato: $dato")
        }
    }
}

/* ================================================================
   4. RANGOS Y BUCLES
   Un bucle repite un bloque de codigo sin escribirlo muchas veces.
   Los rangos (1..3, downTo, step) generan las secuencias a recorrer.
   ================================================================ */
fun demoBucles() {
    imprimirTitulo("4. Rangos y bucles for/while")

    // Rango inclusivo: 1..3 recorre 1, 2 y 3 (incluye ambos extremos).
    println("-- Conteo normal (1..3) --")
    for (i in 1..3) {
        println("  Numero: $i")
    }

    // downTo: cuenta hacia atras, de 3 a 1.
    println("-- Conteo regresivo (3 downTo 1) --")
    for (i in 3 downTo 1) {
        println("  Despegue en: $i")
    }

    // step: avanza dando saltos. Aqui de 2 en 2: 2, 4, 6.
    println("-- Pares del 2 al 6 (step 2) --")
    for (i in 2..6 step 2) {
        println("  Par: $i")
    }

    // while: repite MIENTRAS la condicion sea verdadera.
    println("-- while (cuenta hasta 3) --")
    var contador = 1   // 'var' = variable que SI puede cambiar de valor
    while (contador <= 3) {
        println("  Vuelta numero $contador")
        contador++   // IMPORTANTE: sin esto el contador nunca crece = bucle infinito
    }
}

/* ================================================================
   5. PROYECTO INTEGRADOR: Simulador financiero
   Junta todo lo aprendido: variables, un bucle 'for' y un 'when'
   con rangos para dar un diagnostico final.
   ================================================================ */
fun proyectoIntegrador() {
    imprimirTitulo("5. SIMULADOR FINANCIERO EXPRESS")

    var saldo = 500.0            // saldo inicial (var porque va a cambiar)
    val ahorroMensual = 100.0    // cuanto ahorramos cada mes (fijo)
    val mesesSimulacion = 3      // cuantos meses simulamos (fijo)

    // \$ imprime un signo $ literal; $saldo imprime el valor de la variable.
    println("Saldo inicial: \$$saldo")
    println("Ahorrando \$$ahorroMensual durante $mesesSimulacion meses:\n")

    // Bucle for: por cada mes sumamos el ahorro al saldo y lo mostramos.
    for (mes in 1..mesesSimulacion) {
        saldo += ahorroMensual   // equivale a: saldo = saldo + ahorroMensual
        println("  Mes $mes: saldo acumulado = \$$saldo")
    }

    // when con rangos: elegimos el diagnostico segun donde caiga el saldo final.
    // 'in 500.0..999.9' comprueba si el saldo esta dentro de ese rango.
    val diagnostico = when {
        saldo >= 1000.0        -> "Excelente capacidad de ahorro"
        saldo in 500.0..999.9  -> "Salud financiera moderada"
        else                   -> "Requiere ajustar presupuesto"
    }

    println("\nDiagnostico final: $diagnostico")
}