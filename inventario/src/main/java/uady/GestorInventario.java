package uady;
import java.util.Locale;


/**
 * Utilidades de inventario: cálculo de precios, verificación de existencias
 * y generación de códigos de lote.
 * <p>
 * Concentra las reglas de negocio de validación en un solo lugar, de modo que
 * los datos inválidos se rechacen con un error claro en vez de producir
 * precios o códigos incorrectos.
 * </p>
 *
 * @author Edrei Lizama
 * @version 1.1
 */
public class GestorInventario {

    /** Descuento adicional que se otorga a los clientes frecuentes (5%). */
    private static final double DESCUENTO_CLIENTE_FRECUENTE = 0.05;

    /**
     * Crea un gestor de inventario. No guarda estado interno, por lo que una
     * misma instancia puede reutilizarse sin riesgo entre varias operaciones.
     */
    public GestorInventario() {
        // Sin estado que inicializar.
    }

    /**
     * Calcula el precio final de un producto: primero aplica el descuento
     * porcentual y, si el cliente es frecuente, un 5% adicional.
     * <p>
     * El 5% de cliente frecuente se calcula sobre el total ya descontado y no
     * sobre el precio base, por lo que ambos beneficios nunca suman más del
     * 100% del precio original y el resultado no puede ser negativo.
     * </p>
     *
     * @param precioBase          precio original del producto; debe ser mayor o igual a 0
     * @param porcentajeDescuento descuento a aplicar, expresado entre 0 y 100 (ambos incluidos)
     * @param esClienteFrecuente  {@code true} si corresponde el descuento adicional de fidelidad
     * @return el precio final después de aplicar los descuentos
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} está fuera del rango 0-100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (!Double.isFinite(precioBase) || precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (!Double.isFinite(porcentajeDescuento) || porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * DESCUENTO_CLIENTE_FRECUENTE);
        }
        return total;
    }

    /**
     * Indica si el almacén puede surtir una solicitud.
     * <p>
     * El stock es suficiente cuando iguala o supera lo solicitado, porque
     * vender la última unidad disponible es una operación válida. Los datos
     * sin sentido (stock negativo o cantidad no positiva) se consideran "no
     * surtible" en lugar de lanzar excepción, para que el flujo de venta
     * pueda rechazar el pedido sin interrumpirse.
     * </p>
     *
     * @param stockActual        unidades disponibles en almacén
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor a 0
     * @return {@code true} si los datos son válidos y {@code stockActual >= cantidadSolicitada};
     *         {@code false} en cualquier otro caso
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el identificador de un lote con el formato {@code CATEGORIA-numero}.
     * <p>
     * La categoría se normaliza (sin espacios en los extremos y en mayúsculas)
     * para evitar códigos duplicados que solo difieran en el formato. Si no hay
     * categoría utilizable se devuelve {@code null} en vez de lanzar excepción,
     * y así el llamador decide cómo tratar la ausencia de código.
     * </p>
     *
     * @param categoria categoría del producto; puede ser {@code null} o estar en blanco
     * @param numero    consecutivo del lote; debe ser mayor a 0
     * @return el código normalizado (por ejemplo {@code "ABC-5"}), o {@code null}
     *         si la categoría es nula o está en blanco
     * @throws IllegalArgumentException si hay categoría válida y {@code numero} es menor o igual a 0
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor a cero");
        }
        return categoria.trim().toUpperCase(Locale.ROOT) + "-" + numero;
    }
}
