import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CarniceriaSevicio servicio = new CarniceriaSevicio();
        boolean ejecutando = true;

        System.out.println("Bienvenido a Carnicería La Nueva Blanca");

        while (ejecutando) {
            System.out.println("MENÚ PRINCIPAL");
            System.out.println("1. Ver menú e inventario");
            System.out.println("2. Agregar corte al pedido");
            System.out.println("3. Ver pedido actual");
            System.out.println("4. Confirmar pedido");
            System.out.println("5. Cancelar pedido");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1 -> servicio.mostrarInventario();
                    case 2 -> {
                        servicio.mostrarInventario();
                        System.out.print("Código del corte (ej. R01): ");
                        String codigo = scanner.nextLine();

                        System.out.print("Cantidad en kg: ");
                        double kilos = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("Preparación (ej. molida, cubos, normal): ");
                        String prep = scanner.nextLine();

                        servicio.agregarAlPedido(codigo, kilos, prep);
                        System.out.println("Corte agregado al pedido.");
                    }
                    case 3 -> servicio.mostrarPedido();
                    case 4 -> servicio.confirmarPedido();
                    case 5 -> servicio.cancelarPedido();
                    case 6 -> {
                        ejecutando = false;
                        System.out.println("¡Gracias por tu visita!");
                    }
                    default -> System.out.println("Opción no válida. Intenta del 1 al 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error de entrada: debes ingresar un número válido.");
                scanner.nextLine();//limpia la palabra invalida
            } catch (IllegalArgumentException e) {
                System.out.println("Dato inválido: " + e.getMessage());
            } catch (Productonodisponible e) {
                System.out.println("Producto no disponible: " + e.getMessage());
            } catch (PedidoCancelado e) {
                System.out.println("Aviso de pedido: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
