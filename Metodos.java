import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    public Stack<Objpagina> ingresarPagina(Stack<Objpagina> pila, Scanner sc) {
        boolean op = true;
        while (op) {
            Objpagina o = new Objpagina();
            System.out.println("Digite la dirección de la página:");
            o.setUrl(sc.nextLine());
            System.out.println("Digite el título de la página:");
            o.setTitulo(sc.nextLine());
            System.out.println("Digite la fecha de acceso:");
            o.setFechaAcceso(sc.nextLine());
            
            pila.push(o); 

            System.out.println("¿Desea visitar otra página? 1) Sí, 2) No");
            if (sc.nextInt() == 2) op = false;
            sc.nextLine(); 
        }
        return pila;
    }

    public void retrocederPag(Stack<Objpagina> pila) {
        if (pila.isEmpty()) {
            System.out.println("No hay historial para retroceder."); 
        } else {
            pila.pop(); 
            if (pila.isEmpty()) {
                System.out.println("Has vuelto al inicio, no hay página anterior.");
            } else {
                Objpagina actual = pila.peek(); 
                System.out.println("Retrocediste a: " + actual.getTitulo() + " (" + actual.getUrl() + ")");
            }
        }
    }

    public void mostrarHistorial(Stack<Objpagina> p) {
        if (p.isEmpty()) {
            System.out.println("El historial está vacío.");
        } else {
            System.out.println("Historial de navegación (LIFO):");
            for (int i = p.size() - 1; i >= 0; i--) { 
                Objpagina o = p.get(i);
                System.out.println("- " + o.getTitulo() + " | URL: " + o.getUrl());
            }
        }
    }

    

    public Queue<Objcliente> encolarCliente(Queue<Objcliente> cola, Scanner sc) {
        boolean op = true;
        while (op) {
            Objcliente o = new Objcliente();
            System.out.println("Digite el nombre del cliente:");
            o.setNombre(sc.nextLine());
            System.out.println("Digite el ID (número de turno):");
            o.setId(sc.nextInt());
            sc.nextLine(); 
            System.out.println("Digite la hora de llegada:");
            o.setHoraLlegada(sc.nextLine());
            System.out.println("Digite el tipo de servicio:");
            o.setTipoServicio(sc.nextLine());
            o.setAtendido(false); 

            cola.offer(o); 

            System.out.println("¿Desea encolar otro cliente? 1) Sí, 2) No");
            if (sc.nextInt() == 2) op = false;
            sc.nextLine();
        }
        return cola;
    }

    public Queue<Objcliente> atenderCliente(Queue<Objcliente> cola, Queue<Objcliente> atendidos) {
        if (cola.isEmpty()) {
            System.out.println("No hay clientes en la fila.");
        } else {
            Objcliente atendido = cola.poll(); 
            atendido.setAtendido(true); 
            atendidos.offer(atendido);
            System.out.println("Atendiendo ahora a: " + atendido.getNombre());
        }
        return atendidos;
    }

    public void verSiguiente(Queue<Objcliente> cola) {
        if (cola.isEmpty()) {
            System.out.println("La cola está vacía.");
        } else {
            Objcliente proximo = cola.peek(); 
            System.out.println("Siguiente en turno: " + proximo.getNombre() + " (Turno #" + proximo.getId() + ")"); 
        }
    }

    public void mostrarTurnos(Queue<Objcliente> pendientes, Queue<Objcliente> atendidos) {
        System.out.println("--- CLIENTES PENDIENTES ---"); 
        for (Objcliente o : pendientes) { 
            System.out.println("ID: " + o.getId() + " | Cliente: " + o.getNombre());
        }
        System.out.println("--- CLIENTES ATENDIDOS ---"); 
        for (Objcliente o : atendidos) {
            System.out.println("ID: " + o.getId() + " | Cliente: " + o.getNombre() + " (Procesado)");
        }
    }
}