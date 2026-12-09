public class exepciones extends Exception {
    // se crean los dos tipos de exepciones que se van autilizar 
    public void Productonodisponible (String Mensaje){
        Mensaje ="Producto no disponible";
        System.out.println(Mensaje);
    }
    public void PedidoCancelado (String Aviso){
        Aviso = "Su pedido se cancelo";
        System.out.println(Aviso);
    }
}
