import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class CarniceriaSevicio {
    private final Map<String, cortedecarne> inventario = new TreeMap<>();
    private final List<ProductoPedido> pedidoActual = new ArrayList<>();
    private final Set<String> codigosEnPedido = new HashSet<>();

    public void CarniceriaServicio() {
        cargarInventarioInicial();
    }

    private void cargarInventarioInicial() {
        try {
            agregarCorte(new CorteRes("R03", "Diezmillo", 235.00, 12.0));
            agregarCorte(new CorteCerdo("C01", "Costilla", 180.00, 15.0));
            agregarCorte(new CorteRes("R01", "Arrachera marinada", 265.00, 8.5));
            agregarCorte(new CorteCerdo("C02", "Tocino", 140.00, 10.0));
            agregarCorte(new CorteRes("R02", "Pulpa negra", 190.00, 6.0));
        } catch (IllegalArgumentException e) {
            System.out.println("Error al cargar inventario inicial: " + e.getMessage());
        }
    }

    public void agregarCorte(cortedecarne corte) throws IllegalArgumentException {
        if (corte == null) {
            throw new IllegalArgumentException("No se puede registrar un corte nulo.");
        }
        inventario.put(corte.getcodigo().toUpperCase(), corte);
    }

    public void mostrarInventario() {
        System.out.println("INVENTARIO ORDENADO (con tree map)");
        if (inventario.isEmpty()) {
            System.out.println("No hay cortes registrados en el inventario.");
            return;
        }
        for (cortedecarne corte : inventario.values()) {
            System.out.println(corte);
        }
    }

    public void agregarAlPedido(String codigo, double kilos, String preparacion)
            throws Productonodisponible, IllegalArgumentException {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del corte no puede estar vacío.");
        }

        String clave = codigo.trim().toUpperCase();
        cortedecarne corte = inventario.get(clave);

        if (corte == null) {
            throw new Productonodisponible("No existe un corte con el código '" + clave + "'.");
        }

        corte.descontarStock(kilos);

        String prepFinal = "Estándar";
        if (corte instanceof Preparable prep) {
            prep.asignarPreparacion(preparacion);
            prepFinal = prep.getPreparacion();
        }

        pedidoActual.add(new ProductoPedido(corte, kilos, prepFinal));
        codigosEnPedido.add(clave);

        pedidoActual.add(new ProductoPedido(corte, kilos, prepFinal));
        codigosEnPedido.add(clave);
    }

    public void mostrarPedido() throws IllegalArgumentException {
        System.out.println("PEDIDO ACTUAL");
        if (pedidoActual.isEmpty()) {
            System.out.println("El pedido está vacío.");
            return;
        }
        double total = 0.0;
        for (ProductoPedido item : pedidoActual) {
            System.out.println(item);
            total += item.getSubtotal();
        }
        System.out.println("Cortes distintos en el pedido (uso de set): " + codigosEnPedido);
        System.out.printf("TOTAL A PAGAR: $%.2f%n", total);
    }

    public void confirmarPedido() throws PedidoCancelado, IllegalArgumentException {
        if (pedidoActual.isEmpty()) {
            throw new PedidoCancelado("No se puede confirmar un pedido vacío.");
        }
        mostrarPedido();
        System.out.println("¡Pedido confirmado! Pasando a área de corte.");
        pedidoActual.clear();
        codigosEnPedido.clear();
    }

    public void cancelarPedido() throws PedidoCancelado, IllegalArgumentException {
        if (pedidoActual.isEmpty()) {
            throw new PedidoCancelado("No hay ningún pedido activo para cancelar.");
        }
        for (ProductoPedido item : pedidoActual) {
            item.getCorte().devolverStock(item.getKilos());
        }
        pedidoActual.clear();
        codigosEnPedido.clear();
        throw new PedidoCancelado("Pedido cancelado por el usuario. El stock fue restaurado.");
    }
}
