import java.util.List;

public class ProcesadorPedidos {
    
    public void procesarPedido(Pedido pedido) {
        double total = calcularTotal(pedido);
        procesarPago(pedido.getMetodoPago());
        enviarConfirmacion(pedido, total);
        actualizarInventario(pedido);
    }

    private double calcularTotal(Pedido pedido) {
        double total = 0;
        List<Integer> idsProductos = pedido.getIdsProductos();
        List<Integer> cantidades = pedido.getCantidades();

        for (int i = 0; i < idsProductos.size(); i++) {
            double precio = obtenerPrecioProducto(idsProductos.get(i));
            total += precio * cantidades.get(i);
        }
        if (pedido.isDescuento()) {
            total -= total * pedido.getPorcentajeDescuento();
        }
        if (pedido.isEnvioExpress()) {
            total += 10.0;
        }
        return total;
    }

    private void procesarPago(String metodoPago) {
        switch (metodoPago) {
            case "tarjeta" -> System.out.println("Procesando pago con tarjeta...");
            case "paypal" -> System.out.println("Procesando pago con PayPal...");
            default -> throw new IllegalArgumentException("Método de pago no soportado");
        }
    }

    private void enviarConfirmacion(Pedido pedido, double total) {
        System.out.println("Enviando email a: " + pedido.getNombreCliente());
        System.out.println("Dirección de envío: " + pedido.getDireccionCliente());
        System.out.println("Total: $" + total);
    }

    private void actualizarInventario(Pedido pedido) {
        List<Integer> idsProductos = pedido.getIdsProductos();
        List<Integer> cantidades = pedido.getCantidades();

        for (int i = 0; i < idsProductos.size(); i++) {
            int idProducto = idsProductos.get(i);
            int cantidad = cantidades.get(i);
            System.out.println("Actualizando inventario: Producto " + idProducto +
                    ", reducido en " + cantidad + " unidades");
        }
    }

    private double obtenerPrecioProducto(int idProducto) {
        return idProducto * 10.0; 
    }
}
