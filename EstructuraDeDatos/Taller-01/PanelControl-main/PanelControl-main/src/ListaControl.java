import javax.crypto.spec.PSource;
import java.util.Scanner;

class ListaCircular {
    Scanner sc = new Scanner(System.in);
    private Nodo primero = null;
    private Nodo ultimo = null;
    private  Nodo current = null;

    // Método para agregar máquinas al sistema
    public void agregarCancion(String id) {
        Nodo nuevo = new Nodo(id);
        Nodo last = null;

        if (primero == null) {
            primero = nuevo;
            ultimo = nuevo;
            ultimo.siguiente = primero;
            primero.anterior = ultimo;
        } else if (primero.siguiente == null) {
            ultimo = nuevo;
            primero.siguiente = ultimo;
            primero.anterior = ultimo;
        } else {
            ultimo.siguiente = nuevo;
            last = ultimo;
            ultimo = nuevo;
            ultimo.anterior = last;
            ultimo.siguiente = primero;
            primero.anterior = ultimo;
        }
    }

    public void MostrarActual() {
        if (primero == null) return;
        Nodo actual = primero;
        System.out.println("iniciamos en la cancion numero 1 de la lista");
        System.out.println("ingrese 3 para salir en cualquier momento");
        System.out.println("ingrese 4 para eliminar la cancion que se esta reproduciendo actualmente");
        System.out.println("ingrese 1 o 2 para moverse a abajo o arriba de la lista: ");
        String direccion = "";
        while (true) {
            System.out.println("Actualmente en: " + actual.idMaquina);
            direccion = sc.next();
            if (direccion.equalsIgnoreCase("1")){
                actual = actual.anterior;
            } else if (direccion.equalsIgnoreCase("2")) {
                actual = actual.siguiente;
            } else if (direccion.equalsIgnoreCase("3")) {
                System.out.println("El reproductor cerrara");
                System.out.println("Gracias por usar");
                break;
            } else if (direccion.equalsIgnoreCase("4")) {
                actual.anterior.siguiente = actual.siguiente;
                actual.siguiente.anterior = actual.anterior;
                actual = actual.anterior;
                System.out.println("Se elimino exitosamente");
            }else {
                System.out.println("Valor invalido");
            }
        }
    }
}
