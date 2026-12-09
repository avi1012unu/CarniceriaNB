public class ProductoPedido {
    private final cortedecarne corte;
    private final double kilos;
    private final String preparacion;

    public ProductoPedido(cortedecarne corte, double kilos, String preparacion)
            throws IllegalArgumentException {
        if (corte == null) {
            throw new IllegalArgumentException("El corte no puede ser nulo.");
        }
        if (kilos <= 0) {
            throw new IllegalArgumentException("Los kilos del ítem deben ser mayores que 0.");
        }
        this.corte = corte;
        this.kilos = kilos;
        this.preparacion = preparacion;
    }

    public cortedecarne getCorte() {
        return corte;
    }

    public double getKilos() {
        return kilos;
    }

    public double getSubtotal() throws IllegalArgumentException {
        return corte.calcularSubtotal(kilos);
    }

    @Override
    public String toString() {
        try {
            return String.format("- %s (%s) | %.2f kg | Prep: %s | Subtotal: $%.2f",
                    corte.getNombre(), corte.getcodigo(), kilos, preparacion, getSubtotal());
        } catch (IllegalArgumentException e) {
            return String.format("- %s (%s) | %.2f kg | Prep: %s | Error subtotal",
                    corte.getNombre(), corte.getcodigo(), kilos, preparacion);
        }
    }
}
