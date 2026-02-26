public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Ana Perez", "ana@correo.com");

        Producto producto1 = new ProductoFisico("SKU-001", "Cafetera", 850.00, 2.4);
        Producto producto2 = new ProductoDigital("SKU-100", "Curso Java", 199.99, 850.0);

        Pedido pedido = new Pedido(1001, cliente, 5);
        pedido.agregarItem(new ItemPedido(producto1, 1));
        pedido.agregarItem(new ItemPedido(producto2, 2));

        SistemaPedidos sistema = new SistemaPedidos(10);
        sistema.agregarPedido(pedido);

        System.out.println(sistema.resumen());
    }
}

abstract class Persona {
    private int id;
    private String nombre;

    protected Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

class Cliente extends Persona {
    private String email;

    public Cliente(int id, String nombre, String email) {
        super(id, nombre);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

abstract class Producto {
    private String sku;
    private String nombre;
    private double precio;

    protected Producto(String sku, String nombre, double precio) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}

class ProductoFisico extends Producto {
    private double pesoKg;

    public ProductoFisico(String sku, String nombre, double precio, double pesoKg) {
        super(sku, nombre, precio);
        this.pesoKg = pesoKg;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }
}

class ProductoDigital extends Producto {
    private double tamanoMB;

    public ProductoDigital(String sku, String nombre, double precio, double tamanoMB) {
        super(sku, nombre, precio);
        this.tamanoMB = tamanoMB;
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    public void setTamanoMB(double tamanoMB) {
        this.tamanoMB = tamanoMB;
    }
}

class ItemPedido {
    private Producto producto;
    private int cantidad;

    public ItemPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
}

class Pedido {
    private int id;
    private Cliente cliente;
    private ItemPedido[] items;
    private int itemCount;

    public Pedido(int id, Cliente cliente, int capacidadItems) {
        this.id = id;
        this.cliente = cliente;
        this.items = new ItemPedido[capacidadItems];
        this.itemCount = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public boolean agregarItem(ItemPedido item) {
        if (itemCount >= items.length) {
            return false;
        }
        items[itemCount] = item;
        itemCount++;
        return true;
    }

    public ItemPedido[] getItems() {
        ItemPedido[] copia = new ItemPedido[itemCount];
        for (int i = 0; i < itemCount; i++) {
            copia[i] = items[i];
        }
        return copia;
    }

    public double getTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].getSubtotal();
        }
        return total;
    }

    public String resumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido #").append(id).append("\n");
        sb.append("Cliente: ").append(cliente.getNombre()).append("\n");
        for (int i = 0; i < itemCount; i++) {
            ItemPedido item = items[i];
            sb.append("- ")
              .append(item.getProducto().getNombre())
              .append(" x ")
              .append(item.getCantidad())
              .append(" = ")
              .append(String.format("%.2f", item.getSubtotal()))
              .append("\n");
        }
        sb.append("Total: ").append(String.format("%.2f", getTotal()));
        return sb.toString();
    }
}

class SistemaPedidos {
    private Pedido[] pedidos;
    private int pedidoCount;

    public SistemaPedidos(int capacidad) {
        this.pedidos = new Pedido[capacidad];
        this.pedidoCount = 0;
    }

    public boolean agregarPedido(Pedido pedido) {
        if (pedidoCount >= pedidos.length) {
            return false;
        }
        pedidos[pedidoCount] = pedido;
        pedidoCount++;
        return true;
    }

    public Pedido[] getPedidos() {
        Pedido[] copia = new Pedido[pedidoCount];
        for (int i = 0; i < pedidoCount; i++) {
            copia[i] = pedidos[i];
        }
        return copia;
    }

    public String resumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Sistema de Pedidos\n");
        sb.append("Total de pedidos: ").append(pedidoCount).append("\n\n");
        for (int i = 0; i < pedidoCount; i++) {
            sb.append(pedidos[i].resumen()).append("\n\n");
        }
        return sb.toString().trim();
    }
}
