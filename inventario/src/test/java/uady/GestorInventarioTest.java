package uady;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de {@link GestorInventario}.
 * Estructura AAA (Arrange, Act, Assert); cada prueba es independiente (FIRST)
 * y no usa estructuras de control.
 */
class GestorInventarioTest {

    private static final double DELTA = 0.0001;

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // ===================== calcularPrecioFinal =====================

    @Test
    void calcularPrecioFinalConDescuentoNormalAplicaElDescuento() {
        // Arrange
        double precioBase = 200.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 10, false);

        // Assert
        assertEquals(180.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalConDescuentoCeroNoCambiaElPrecio() {
        // Arrange
        double precioBase = 100.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 0, false);

        // Assert
        assertEquals(100.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalConDescuentoCienRetornaCero() {
        // Arrange
        double precioBase = 100.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 100, false);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalClienteFrecuenteAplicaCincoPorCientoSobreElTotalDescontado() {
        // Arrange
        double precioBase = 100.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 10, true);

        // Assert
        assertEquals(85.5, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalPrecioNegativoLanzaExcepcion() {
        // Arrange
        double precioBase = -1.0;

        // Act
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, 10, false));

        // Assert
        assertEquals("El precio no puede ser negativo", excepcion.getMessage());
    }

    @Test
    void calcularPrecioFinalDescuentoNegativoLanzaExcepcion() {
        // Arrange
        double descuentoInvalido = -10.0;

        // Act
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));

        // Assert
        assertEquals("El porcentaje de descuento debe estar entre 0 y 100", excepcion.getMessage());
    }

    @Test
    void calcularPrecioFinalDescuentoMayorACienLanzaExcepcion() {
        // Arrange
        double descuentoInvalido = 150.0;

        // Act
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));

        // Assert
        assertEquals("El porcentaje de descuento debe estar entre 0 y 100", excepcion.getMessage());
    }

    // ===================== hayStockSuficiente =====================

    @Test
    void hayStockSuficienteConStockMayorQueLoSolicitadoRetornaTrue() {
        // Arrange
        int stock = 10;
        int solicitado = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertTrue(resultado, "Con 10 en stock se pueden surtir 5");
    }

    @Test
    void hayStockSuficienteConStockExactoIgualALoSolicitadoRetornaTrue() {
        // Arrange
        int stock = 10;
        int solicitado = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertTrue(resultado, "Con stock exacto se puede vender la ultima unidad");
    }

    @Test
    void hayStockSuficienteConStockMenorQueLoSolicitadoRetornaFalse() {
        // Arrange
        int stock = 5;
        int solicitado = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertFalse(resultado, "Con 5 en stock no se pueden surtir 10");
    }

    @Test
    void hayStockSuficienteConCantidadCeroRetornaFalse() {
        // Arrange
        int cantidadInvalida = 0;

        // Act
        boolean resultado = gestor.hayStockSuficiente(10, cantidadInvalida);

        // Assert
        assertFalse(resultado, "Una cantidad de cero no es una solicitud valida");
    }

    @Test
    void hayStockSuficienteConCantidadNegativaRetornaFalse() {
        // Arrange
        int cantidadInvalida = -3;

        // Act
        boolean resultado = gestor.hayStockSuficiente(10, cantidadInvalida);

        // Assert
        assertFalse(resultado, "Una cantidad negativa no es una solicitud valida");
    }

    @Test
    void hayStockSuficienteConStockNegativoRetornaFalse() {
        // Arrange
        int stockInvalido = -1;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockInvalido, 1);

        // Assert
        assertFalse(resultado, "Un stock negativo nunca puede surtir un pedido");
    }

    // ===================== generarCodigoLote =====================

    @Test
    void generarCodigoLoteConCategoriaValidaRetornaCodigoNormalizado() {
        // Arrange
        String categoria = "  abc ";

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 5);

        // Assert
        assertEquals("ABC-5", resultado);
    }

    @Test
    void generarCodigoLoteConCategoriaNulaRetornaNull() {
        // Arrange
        String categoria = null;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteConCategoriaEnBlancoRetornaNull() {
        // Arrange
        String categoria = "   ";

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteConNumeroCeroLanzaExcepcion() {
        // Arrange
        int numeroInvalido = 0;

        // Act
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ABC", numeroInvalido));

        // Assert
        assertEquals("El número de lote debe ser mayor a cero", excepcion.getMessage());
    }

    @Test
    void generarCodigoLoteConNumeroNegativoLanzaExcepcion() {
        // Arrange
        int numeroInvalido = -4;

        // Act
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ABC", numeroInvalido));

        // Assert
        assertEquals("El número de lote debe ser mayor a cero", excepcion.getMessage());
    }
}
