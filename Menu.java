import java.util.*;

public class Menu {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Metodos met = new Metodos();

        Stack<Objpagina> pila = new Stack<>();
        Queue<Objcliente> cola = new LinkedList<>();
        Queue<Objcliente> atendidos = new LinkedList<>();
        boolean continuar = true;
        
    

        while (continuar) {
            System.out.println("---------MENU---------");
            System.out.println("---------PILA---------");
            System.out.println("1) Visitar pagina");
            System.out.println("2) Retroceder");
            System.out.println("3) Ver historial");
            System.out.println("---------COLA---------");
            System.out.println("4) Llegada cliente");
            System.out.println("5) Atender cliente");
            System.out.println("6) Ver siguiente");
            System.out.println("7) Ver todos los turnos");
            System.out.println("8) Salir");

            System.out.print("Seleccione una opción: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    pila = met.ingresarPagina(pila, sc);
                    break;
                
                case 2:
                    met.retrocederPag(pila);
                    break;

                case 3:
                    met.mostrarHistorial(pila);
                    break;

                case 4:
                    cola = met.encolarCliente(cola, sc);
                    break;

                case 5:
                    atendidos = met.atenderCliente(cola, atendidos);
                    break;

                case 6:
                    met.verSiguiente(cola);
                    break;

                case 7:
                    met.mostrarTurnos(cola, atendidos);
                    break;

                case 8:
                    continuar = false;
                    System.out.println("Saliendo del sistema...");
                    break;
            
                default:
                    System.out.println("opcion no valida");
                    break;
            }
        }
    }
}
