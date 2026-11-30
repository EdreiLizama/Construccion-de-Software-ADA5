# ADA5 - GestorInventario

Actividad de Aprendizaje 5 · Construcción de Software · UADY, Facultad de Matemáticas.

## Descripción
Módulo heredado `GestorInventario` con tres operaciones: cálculo de precio final,
verificación de stock y generación de códigos de lote. En esta versión se
corrigieron defectos, se agregaron pruebas unitarias y se documentó con Javadoc.

## Cambios de esta versión (v1.1)

### Defectos corregidos
1. `calcularPrecioFinal`: ahora valida que el porcentaje de descuento esté entre 0 y 100
   (antes aceptaba valores negativos o mayores a 100 y producía precios incorrectos).
2. `hayStockSuficiente`: el stock exacto ahora cuenta como suficiente (`>=` en lugar de `>`).
3. `generarCodigoLote`: lanza `IllegalArgumentException` si el número de lote es 0 o negativo.

### Pruebas agregadas
`GestorInventarioTest` (JUnit 5, estructura AAA, sin `if` ni ciclos): casos normales
y límite como descuento 0% y 100%, descuento inválido, stock exacto, categoría nula o
vacía y número de lote inválido.

### Documentación
Javadoc en la clase y en todos los métodos públicos, con `@author`, `@version`,
`@param`, `@return` y `@throws`. El HTML generado está en la carpeta [`docs/`](docs/index.html).

## Cómo ejecutar
```bash
mvn test                # ejecutar pruebas
javadoc -d docs -author -version -encoding UTF-8 -docencoding UTF-8 -charset UTF-8 src/main/java/GestorInventario.java
```

## Flujo de Git
`main` (código base) → rama `feature-pruebas-doc` (pruebas, correcciones y documentación) → merge a `main`.