import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaCircular ListaDeReproduccion = new ListaCircular();
        //poder moverse entre las canciones
        String siOno = "";
        String NuevaCancion = "";
        while(true){
            System.out.println("¿Desea ingresar otra cancion? (s/n): ");
            siOno = sc.next();
            if(siOno.equalsIgnoreCase("s")){
                System.out.println("Ingrese una cancion");
                NuevaCancion = sc.next();
                ListaDeReproduccion.agregarCancion(NuevaCancion);
            } else if (siOno.equalsIgnoreCase("n")) {
                System.out.println("No se agregara ninguna cancion nueva");
                break;
            } else {
                System.out.println("No valido");
            }
        }

        ListaDeReproduccion.MostrarActual();

    }
}