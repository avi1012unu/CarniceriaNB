public class PedidoCancelado extends Exception {
     public  PedidoCancelado (String Aviso){
         Aviso="Producto no disponible";
        System.out.println(Aviso);
    }
}
