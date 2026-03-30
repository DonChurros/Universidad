package org.example;
import java.util.Scanner;
public class ListaDoble {
    Scanner sc = new Scanner(System.in);
    Nodo head = null;


    public Nodo Add(int dato){
        Nodo NuevoNodo = new Nodo(dato);
        if(head == null){
            head = NuevoNodo;
        }else {
            Nodo Current = head;
            Nodo Last = null;

            while(Current.PunteroF != null){
                Last = Current;
                Current = Current.PunteroF;
                Current.PunteroB = Last;

            }
            Current.PunteroF = NuevoNodo;

        }
        return NuevoNodo;
    }

    public void Print(){
        Nodo Current = head;

        String Continuar = "s";

        while(Current != null){
            System.out.print("[" + Current.Dato + "]" + " => ");
            Current = Current.PunteroF;
        }
        Current = head;
        System.out.print("null");
        while(Continuar.equalsIgnoreCase("s")) {
            System.out.println("usted esta en : " + Current.Dato);
            System.out.println("Ingrese N para detener");
            System.out.println("Desea moverse a la derecha (R) o a la izquierda(L)?: ");
            Continuar = sc.next();
            if(Continuar.equalsIgnoreCase("L")){
                Current = Current.PunteroB;
            } else if(Continuar.equalsIgnoreCase("R")){
                Current = Current.PunteroF;
            } else if (Continuar.equalsIgnoreCase("n")){
                break;
            }
            Continuar = "s";

        }
    }


}
