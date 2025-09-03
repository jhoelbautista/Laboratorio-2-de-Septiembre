import java.util.Arrays;

public class MainPedidos {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(
                1,
                "Juan Pérez",
                "Av. Principal 123",
                Arrays.asList(1, 2, 3),
                Arrays.asList(2, 1, 4),
                true,
                0.1,
                true,
                "tarjeta"
        );

        ProcesadorPedidos procesador = new ProcesadorPedidos();
        procesador.procesarPedido(pedido);
    }
}
