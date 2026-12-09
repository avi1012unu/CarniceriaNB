public abstract class cortedecarne {
    //se crea una calse abtrasta con sus distintos metdos y su repectivo overide
    private String codigo;
    private String nombre;
    private double precioporKg;
    private double stockg;

    public cortedecarne(String codigo, String nombre, double precioporKg, double stockkg)
            throws IllegalArgumentException {
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecioPorKg(precioporKg);
        setStockKg(stockg);

    }

    public String getcodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioPorKg() {
        return precioporKg;
    }

    public void setPrecioPorKg(double precioPorKg) throws IllegalArgumentException {
        if (precioPorKg <= 0) {
            throw new IllegalArgumentException("El precio por kg debe ser mayor que 0.");
        }
        this.precioporKg = precioPorKg;
    }

    public double getStocKg() {
        return stockg;
    }

    public void setStockKg(double stockKg) throws IllegalArgumentException {
        if (stockKg < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stockg = stockKg;
    }

    public void descontarStock(double kilos)
            throws exepciones, IllegalArgumentException {
        if (kilos <= 0) {
            throw new IllegalArgumentException("La cantidad en kg debe ser mayor que 0.");
        }
        if (kilos > this.stockg) {
            throw new IllegalArgumentException(
                    "Stock insuficiente para '" + nombre + "'. Disponible: " + stockg + " kg.");
        }
        this.stockg -= kilos;
    }

    public void devolverStock(double kilos) throws IllegalArgumentException {
        if (kilos <= 0) {
            throw new IllegalArgumentException("No se puede devolver una cantidad menor o igual a 0 kg.");
        }
        this.stockg += kilos;
    }

    public abstract double calcularSubtotal(double kilos) throws IllegalArgumentException;

    public abstract String getTipoCategoria();

    @Override
    public String toString() {
        return String.format("[%s] %-18s | %-6s | $%6.2f/kg | Stock: %5.2f kg",
                codigo, nombre, getTipoCategoria(), precioporKg, stockg);

    }
}
