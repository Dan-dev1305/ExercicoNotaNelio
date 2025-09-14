package Program;

import Entities.Student;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        Scanner sc = new Scanner(System.in);
        s.name = sc.nextLine();
        s.primeiraNota = sc.nextDouble();
        s.segundaNota = sc.nextDouble();
        s.terceiraNota = sc.nextDouble();

        s.mostrarResultado();




    }
}