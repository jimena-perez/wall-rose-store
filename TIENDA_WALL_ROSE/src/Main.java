public class Main {

    public static void main(String[] args) {

        Controladora control = Controladora.getInstancia();

        System.out.println("Clientes cargados:");
        for (Cliente c : control.getClientes()) {
            System.out.println(c.getNombre());
        }

        System.out.println("\nProductos cargados:");
        for (Producto p : control.getProductos()) {
            System.out.println(p.getNombre() + " - " + p.getPrecio());
        }
    }
}
