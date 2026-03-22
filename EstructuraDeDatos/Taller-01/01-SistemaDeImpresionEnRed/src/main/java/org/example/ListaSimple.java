package org.example;

public class ListaSimple {
    Nodo head = null;


    public Nodo Add(int dato){
        Nodo NuevoNodo = new Nodo(dato);
        if(head == null){
            head = NuevoNodo;
        }else {
            Nodo Current = head;

            while(Current.Puntero != null){
                Current = Current.Puntero;
            }
            Current.Puntero = NuevoNodo;
        }
        return NuevoNodo;
    }

    public void make(){
        if(head == null){
            System.out.println("No habia nada en la lista :)");
        } else {
            head = head.Puntero;
        }
    }

    public void Print(){
        Nodo Current = head;
        System.out.println("");
        while(Current != null) {
            System.out.print("["+Current.Dato+"]" + " => ");
            Current = Current.Puntero;
        }
        System.out.print("null");
    }
}



















































