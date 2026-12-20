import java.util.ArrayList;

public class Controladora {

    private static Controladora instancia;

    private ArrayList<Cliente> clientes;
    private ArrayList<Producto> productos;
    private ArrayList<OrdenCompra> ordenes;
    private int contadorOrdenes;

    private Controladora() {
        clientes = new ArrayList<>();
        productos = new ArrayList<>();
        ordenes = new ArrayList<>();
        contadorOrdenes = 1;

        cargarDatos();
    }

    public static Controladora getInstancia() {
        if (instancia == null) {
            instancia = new Controladora();
        }
        return instancia;
    }

    private void cargarDatos() {
        cargarClientesDesdeArchivo();
        cargarProductosDesdeArchivo();

        if (clientes.isEmpty() && productos.isEmpty()) {
            cargarDatosDefault();
        }

        cargarOrdenesDesdeArchivo();
    }

    private void cargarDatosDefault() {
        clientes.add(new Cliente("1", "Laura Vega", "laura.vega@example.com"));
        clientes.add(new Cliente("2", "Marco Solis", "marco.solis@example.com"));
        clientes.add(new Cliente("3", "Daniela Rojas", "daniela.rojas@example.com"));

        productos.add(new Producto("P01", "arroz", 3000, 20));
        productos.add(new Producto("P02", "peluche", 20000, 15));
        productos.add(new Producto("P03", "taza", 2000, 10));
    }

    private void cargarClientesDesdeArchivo() {
        ArrayList<String> lineas = LectorDatos.leerLineas("clientes.txt");

        for (String linea : lineas) {
            String[] partes = linea.split(";");

            if (partes.length == 3) {
                String id = partes[0];
                String nombre = partes[1];
                String email = partes[2];

                clientes.add(new Cliente(id, nombre, email));
            }
        }
    }

    private void cargarProductosDesdeArchivo() {
        ArrayList<String> lineas = LectorDatos.leerLineas("productos.txt");

        for (String linea : lineas) {
            String[] partes = linea.split(";");

            if (partes.length == 4) {
                String codigo = partes[0];
                String nombre = partes[1];
                double precio = Double.parseDouble(partes[2]);
                int existencias = Integer.parseInt(partes[3]);

                productos.add(new Producto(codigo, nombre, precio, existencias));
            }
        }
    }

    private void cargarOrdenesDesdeArchivo() {
        ArrayList<String> lineas = LectorDatos.leerLineas("ordenes.txt");

        for (String linea : lineas) {
            String[] partes = linea.split(";");

            if (partes.length >= 4) {
                int idOrden = Integer.parseInt(partes[0]);
                String idCliente = partes[1];

                Cliente cliente = buscarCliente(idCliente);

                if (cliente != null) {
                    OrdenCompra orden = new OrdenCompra(idOrden, cliente);
                    ordenes.add(orden);

                    if (idOrden >= contadorOrdenes) {
                        contadorOrdenes = idOrden + 1;
                    }
                }
            }
        }
    }

    public void guardarDatos() {
        guardarClientes();
        guardarProductos();
        guardarOrdenes();
    }

    private void guardarClientes() {
        String contenido = "";

        for (Cliente cliente : clientes) {
            contenido += cliente.getId() + ";"
                    + cliente.getNombre() + ";"
                    + cliente.getEmail() + "\n";
        }

        ArchivoDatos.guardarTexto("clientes.txt", contenido);
    }

    private void guardarProductos() {
        String contenido = "";

        for (Producto producto : productos) {
            contenido += producto.getCodigo() + ";"
                    + producto.getNombre() + ";"
                    + producto.getPrecio() + ";"
                    + producto.getExistencias() + "\n";
        }

        ArchivoDatos.guardarTexto("productos.txt", contenido);
    }

    private void guardarOrdenes() {
        String contenido = "";

        for (OrdenCompra orden : ordenes) {
            contenido += orden.getId() + ";"
                    + orden.getCliente().getId() + ";"
                    + orden.getCliente().getNombre() + ";"
                    + orden.getTotal() + "\n";
        }

        ArchivoDatos.guardarTexto("ordenes.txt", contenido);
    }

    public boolean agregarCliente(String id, String nombre, String email) {
        if (buscarCliente(id) == null) {
            clientes.add(new Cliente(id, nombre, email));
            return true;
        }
        return false;
    }

    public Cliente buscarCliente(String id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }
        return null;
    }

    public boolean agregarProducto(String codigo, String nombre, double precio, int existencias) {
        if (buscarProducto(codigo) == null) {
            productos.add(new Producto(codigo, nombre, precio, existencias));
            return true;
        }
        return false;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo().equals(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public OrdenCompra crearOrden(String idCliente) {
        Cliente cliente = buscarCliente(idCliente);

        if (cliente != null) {
            OrdenCompra orden = new OrdenCompra(contadorOrdenes, cliente);
            ordenes.add(orden);
            contadorOrdenes++;
            return orden;
        }

        return null;
    }

    public boolean agregarProductoAOrden(int idOrden, String codigoProducto, int cantidad) {
        OrdenCompra orden = buscarOrden(idOrden);
        Producto producto = buscarProducto(codigoProducto);

        if (orden != null && producto != null) {
            if (producto.descontarExistencias(cantidad)) {
                orden.agregarLinea(producto, cantidad);
                return true;
            }
        }

        return false;
    }

    public OrdenCompra buscarOrden(int idOrden) {
        for (OrdenCompra orden : ordenes) {
            if (orden.getId() == idOrden) {
                return orden;
            }
        }
        return null;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public ArrayList<OrdenCompra> getOrdenes() {
        return ordenes;
    }
}