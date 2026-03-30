package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ListaSimple List = new ListaSimple();
        List.Add(4);
        List.Add(4);
        List.Print();
        List.make();
        List.Print();
        List.Add(5);
        List.Add(9);
        List.make();
        List.Print();
    }
}