public class ControladorErroresCentral {
    private final ValidadorPedido validador = new ValidadorPedido();

    // TODO 3: Ejecutar validador.confirmar(...) dentro de un bloque try-catch centralizado:
    // - exito -> "[200 OK] " + resultado
    // - StockInsuficienteException -> "[409 " + e.getCodigoError() + "] " + e.getMessage()
    // - DatosPedidoInvalidosException -> "[400 " + e.getCampo().toUpperCase() + "] " + e.getMessage()
    // - NegocioException -> "[422 " + e.getCodigoError() + "] " + e.getMessage()
    public String procesarPedido(String producto, int cantidad, double precioUnitario, int stockDisponible) {
        try {
            return "[200 OK] " + validador.confirmar(producto, cantidad, precioUnitario, stockDisponible);
        } catch (StockInsuficienteException e) {
            return "[409 " + e.getCodigoError() + "] " + e.getMessage();
        } catch (DatosPedidoInvalidosException e) {
            return "[400 " + e.getCampo().toUpperCase() + "] " + e.getMessage();
        } catch (NegocioException e) {
            return "[422 " + e.getCodigoError() + "] " + e.getMessage();
        }
    }
}
