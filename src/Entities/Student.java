package Entities;

public class Student {
    public String name;
    public double primeiraNota;
    public double segundaNota;
    public double terceiraNota;
    public double grade;
    public String result;
    public double missing;


    public void mostrarResultado(){
        grade = primeiraNota + segundaNota + terceiraNota;
        System.out.println("Final Grade: " + grade);
        if (grade >= 60){
            result = "Pass";
            System.out.println(result);
        }else {
            result = "Failed";
            missing = 60 - grade;
            System.out.println(result);
            System.out.printf("Missing %.2f points", missing);
        }

        //System.out.println(result);
    }




}
