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


    @Test
    void calcularPrecioFinalConDescuentoNormalAplicaElDescuento() {
        
        double precioBase = 200.0;

    
        double resultado = gestor.calcularPrecioFinal(precioBase, 10, false);

        
        assertEquals(180.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalConDescuentoCeroNoCambiaElPrecio() {
        
        double precioBase = 100.0;

        
        double resultado = gestor.calcularPrecioFinal(precioBase, 0, false);

        
        assertEquals(100.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalConDescuentoCienRetornaCero() {
        
        double precioBase = 100.0;

        
        double resultado = gestor.calcularPrecioFinal(precioBase, 100, false);

    
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalClienteFrecuenteAplicaCincoPorCientoSobreElTotalDescontado() {
    
        double precioBase = 100.0;

        
        double resultado = gestor.calcularPrecioFinal(precioBase, 10, true);

        
        assertEquals(85.5, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinalPrecioNegativoLanzaExcepcion() {
        
        double precioBase = -1.0;

        
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, 10, false));

        
        assertEquals("El precio no puede ser negativo", excepcion.getMessage());
    }

    @Test
    void calcularPrecioFinalDescuentoNegativoLanzaExcepcion() {
        
        double descuentoInvalido = -10.0;

        
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));

        
        assertEquals("El porcentaje de descuento debe estar entre 0 y 100", excepcion.getMessage());
    }

    @Test
    void calcularPrecioFinalDescuentoMayorACienLanzaExcepcion() {
        
        double descuentoInvalido = 150.0;

        
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));

        
        assertEquals("El porcentaje de descuento debe estar entre 0 y 100", excepcion.getMessage());
    }

    

    @Test
    void hayStockSuficienteConStockMayorQueLoSolicitadoRetornaTrue() {
        
        int stock = 10;
        int solicitado = 5;

    
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        
        assertTrue(resultado, "Con 10 en stock se pueden surtir 5");
    }

    @Test
    void hayStockSuficienteConStockExactoIgualALoSolicitadoRetornaTrue() {
        
        int stock = 10;
        int solicitado = 10;

        
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        
        assertTrue(resultado, "Con stock exacto se puede vender la ultima unidad");
    }

    @Test
    void hayStockSuficienteConStockMenorQueLoSolicitadoRetornaFalse() {
        
        int stock = 5;
        int solicitado = 10;

    
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        
        assertFalse(resultado, "Con 5 en stock no se pueden surtir 10");
    }

    @Test
    void hayStockSuficienteConCantidadCeroRetornaFalse() {
        
        int cantidadInvalida = 0;

        
        boolean resultado = gestor.hayStockSuficiente(10, cantidadInvalida);
    
        assertFalse(resultado, "Una cantidad de cero no es una solicitud valida");
    }

    @Test
    void hayStockSuficienteConCantidadNegativaRetornaFalse() {
        
        int cantidadInvalida = -3;

        
        boolean resultado = gestor.hayStockSuficiente(10, cantidadInvalida);

        
        assertFalse(resultado, "Una cantidad negativa no es una solicitud valida");
    }

    @Test
    void hayStockSuficienteConStockNegativoRetornaFalse() {
    
        int stockInvalido = -1;

        
        boolean resultado = gestor.hayStockSuficiente(stockInvalido, 1);

    
        assertFalse(resultado, "Un stock negativo nunca puede surtir un pedido");
    }


    @Test
    void generarCodigoLoteConCategoriaValidaRetornaCodigoNormalizado() {
        
        String categoria = "  abc ";

        
        String resultado = gestor.generarCodigoLote(categoria, 5);

        
        assertEquals("ABC-5", resultado);
    }

    @Test
    void generarCodigoLoteConCategoriaNulaRetornaNull() {
        
        String categoria = null;

        
        String resultado = gestor.generarCodigoLote(categoria, 1);

        
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteConCategoriaEnBlancoRetornaNull() {
        
        String categoria = "   ";

        
        String resultado = gestor.generarCodigoLote(categoria, 1);

        
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteConNumeroCeroLanzaExcepcion() {
        
        int numeroInvalido = 0;

        
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ABC", numeroInvalido));

        
        assertEquals("El número de lote debe ser mayor a cero", excepcion.getMessage());
    }

    @Test
    void generarCodigoLoteConNumeroNegativoLanzaExcepcion() {
        
        int numeroInvalido = -4;

        
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ABC", numeroInvalido));

        
        assertEquals("El número de lote debe ser mayor a cero", excepcion.getMessage());
    }
}
