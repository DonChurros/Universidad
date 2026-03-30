public class Nodo {
    String idMaquina;
    Nodo siguiente;
    Nodo anterior;

    public Nodo(String id) {
        this.idMaquina = id;
        this.siguiente = null;
        this.anterior = null;
    }
}
