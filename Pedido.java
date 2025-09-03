import java.util.List;

public class Pedido {
    private int idCliente;
    private String nombreCliente;
    private String direccionCliente;
    private List<Integer> idsProductos;
    private List<Integer> cantidades;
    private boolean descuento;
    private double porcentajeDescuento;
    private boolean envioExpress;
    private String metodoPago;

    public Pedido(int idCliente, String nombreCliente, String direccionCliente,
                  List<Integer> idsProductos, List<Integer> cantidades,
                  boolean descuento, double porcentajeDescuento,
                  boolean envioExpress, String metodoPago) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.direccionCliente = direccionCliente;
        this.idsProductos = idsProductos;
        this.cantidades = cantidades;
        this.descuento = descuento;
        this.porcentajeDescuento = porcentajeDescuento;
        this.envioExpress = envioExpress;
        this.metodoPago = metodoPago;
    }

    // Getters
    public int getIdCliente() { return idCliente; }
    public String getNombreCliente() { return nombreCliente; }
    public String getDireccionCliente() { return direccionCliente; }
    public List<Integer> getIdsProductos() { return idsProductos; }
    public List<Integer> getCantidades() { return cantidades; }
    public boolean isDescuento() { return descuento; }
    public double getPorcentajeDescuento() { return porcentajeDescuento; }
    public boolean isEnvioExpress() { return envioExpress; }
    public String getMetodoPago() { return metodoPago; }
}
