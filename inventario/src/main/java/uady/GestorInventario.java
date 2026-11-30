package uady;
/**
 * Módulo de utilidades para la gestión de inventario: cálculo de precios,
 * verificación de existencias y generación de códigos de lote.
 * <p>
 * Centraliza las reglas de negocio para que cualquier validación de entrada
 * se haga en un único lugar y los llamadores reciban errores claros.
 * </p>
 *
 * @author Tu Nombre Completo
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando primero el descuento
     * porcentual y, después, un 5% adicional si el cliente es frecuente.
     * <p>
     * El descuento de cliente frecuente se aplica sobre el total ya descontado
     * (no sobre el precio base), para que ambos beneficios no se acumulen
     * por encima del precio original.
     * </p>
     *
     * @param precioBase          precio original del producto; debe ser mayor o igual a 0
     * @param porcentajeDescuento descuento a aplicar, expresado de 0 a 100
     * @param esClienteFrecuente  {@code true} si corresponde el 5% adicional por fidelidad
     * @return el precio final tras aplicar los descuentos; nunca es negativo
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} está fuera del rango 0-100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si el inventario puede surtir una solicitud.
     * <p>
     * Se considera suficiente cuando el stock cubre exactamente o excede la
     * cantidad pedida: vender la última unidad disponible es válido.
     * Entradas sin sentido (stock negativo o cantidad no positiva) se tratan
     * como "no surtible" en lugar de lanzar excepción, para que el flujo de
     * venta pueda rechazar el pedido sin interrumpirse.
     * </p>
     *
     * @param stockActual        unidades disponibles en almacén
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor a 0
     * @return {@code true} si {@code stockActual >= cantidadSolicitada} con datos válidos;
     *         {@code false} en caso contrario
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
     * La categoría se normaliza (sin espacios laterales y en mayúsculas) para
     * evitar códigos duplicados que solo difieran en formato. Si la categoría
     * no es utilizable se devuelve {@code null} en lugar de lanzar excepción,
     * de modo que el llamador decida cómo manejar la ausencia de código.
     * </p>
     *
     * @param categoria categoría del producto; puede ser {@code null} o vacía
     * @param numero    consecutivo del lote; debe ser mayor a 0
     * @return el código normalizado (por ejemplo {@code "ABC-5"}), o {@code null}
     *         si la categoría es nula o está en blanco
     * @throws IllegalArgumentException si la categoría es válida y {@code numero} es menor o igual a 0
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor a cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}