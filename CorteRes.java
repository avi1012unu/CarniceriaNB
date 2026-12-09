public class CorteRes  extends cortedecarne implements Preparable{
    
    private String preparacion = "Corte normal";

    public CorteRes(String codigo, String nombre, double precioPorKg, double stockKg)
            throws IllegalArgumentException {
        super(codigo, nombre, precioPorKg, stockKg);
    }

    @Override
    public double calcularSubtotal(double kilos) throws IllegalArgumentException {
        if (kilos <= 0) {
            throw new IllegalArgumentException("Los kilos para calcular subtotal deben ser mayores que 0.");
        }
        double bruto = kilos * getPrecioPorKg();
        return (kilos >= 3.0) ? bruto * 0.95 : bruto;
    }

    @Override
    public String getTipoCategoria() {
        return "RES";
    }

    @Override
    public void asignarPreparacion(String tipoPreparacion) throws IllegalArgumentException {
        if (tipoPreparacion == null || tipoPreparacion.isBlank()) {
            throw new IllegalArgumentException("La preparación no puede estar vacía.");
        }
        this.preparacion = tipoPreparacion.trim();
    }

    @Override
    public String getPreparacion() {
        return preparacion;
    }
}
    
}
