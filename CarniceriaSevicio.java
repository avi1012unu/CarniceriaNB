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
    
}
