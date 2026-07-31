# Tutorial: Control de Flujo en Kotlin

Ejercicio tutorial grupal sobre **toma de decisiones, smart casts, rangos y bucles** en Kotlin. El objetivo es que cualquier companero pueda leer el codigo, ejecutarlo y aprender el tema.

## Que se aprende aqui

| Concepto | Que hace |
|----------|----------|
| `if` como expresion | Decide y ademas **devuelve** un valor que se guarda en una variable |
| `when` | Reemplaza cadenas largas de `if/else if` por un menu limpio de opciones |
| Smart Cast (`is`) | Kotlin convierte el tipo automaticamente tras comprobarlo con `is` |
| Rangos (`1..5`, `downTo`, `step`) | Formas de generar secuencias para recorrer |
| Bucles (`for`, `while`) | Repiten un bloque de codigo sin escribirlo varias veces |

## Como ejecutarlo

### En IntelliJ IDEA
1. Abre el proyecto
2. Abre `src/Main.kt`
3. Haz clic en el triangulo verde junto a `fun main()` y elige **Run 'MainKt'**

### Sin instalar nada (Kotlin Playground)
1. Abre https://play.kotlinlang.org
2. Copia el contenido de `Main.kt`
3. Presiona **Run**

## Que veras al ejecutar

El programa recorre 5 secciones en orden:

1. **if como expresion** — control de acceso por edad y calculo del mayor de dos numeros.
2. **when** — menu de banco y evaluacion de una nota (aprobado/reprobado).
3. **Smart Cast** — recorre una lista mixta y actua distinto segun el tipo de cada dato.
4. **Rangos y bucles** — conteo normal, regresivo, con saltos y un `while`.
5. **Simulador financiero** — junta todo: acumula ahorro mes a mes y da un diagnostico segun el saldo.

## Errores comunes que evita este ejemplo

- **Bucle infinito:** en el `while` siempre se incrementa el contador (`contador++`).
- **`=` vs `==`:** para comparar se usan **dos** signos igual (`==`), no uno.
- **`else` en `when`:** cuando `when` se usa como expresion, la rama `else` es obligatoria.

## Reto para practicar

1. Imprime los numeros impares del 1 al 9 con `step`.
2. Agrega al `when` de la nota una rama "Excelente" para notas mayores o iguales a 9.

## Integrantes del grupo

- Santiago Moreno
- Alexis Castaño 
- Emmanuel Cardozo# Control_De_Flujo_Kotlin
