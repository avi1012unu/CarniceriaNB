public class Productonodisponible extends Exception {
    // se crean los dos tipos de exepciones que se van autilizar 
    public  Productonodisponible (String Mensaje){
        Mensaje ="Producto no disponible";
        System.out.println(Mensaje);
    }
}
