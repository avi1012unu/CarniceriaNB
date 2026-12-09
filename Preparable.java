public interface Preparable {
    void asignarPreparacion(String tipoPreparacion) throws IllegalArgumentException;
    String getPreparacion();
}
// se replica comportamiento como si fuera un mini contrato 
