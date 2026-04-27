package Expreiments.Exp2;

import java.util.Scanner;

public class if_Else {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks"); // Enter the marks of the student
        int marks = sc.nextInt();
        if(marks>90){
            System.out.println("Grade: A");
        }else if(marks >80 && marks <91){
            System.out.println("Grade: B");
        }else if(marks >70 && marks <81){
            System.out.println("Grade: c");
        }else if(marks >60 && marks <71){
            System.out.println("Grade: D");
        }else if(marks <61){
            System.out.println("Grade: E");
        }
    }
}
