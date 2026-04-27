package Expreiments.Exp2;

// Calculator.java
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a op(+-*/) b: ");
        double a = sc.nextDouble();
        char op = sc.next().charAt(0);   // read operator character
        double b = sc.nextDouble();
        switch (op) {
            case '+': System.out.println(a + b); break;
            case '-': System.out.println(a - b); break;
            case '*': System.out.println(a * b); break;
            case '/': System.out.println(b != 0 ? a / b : "Div by 0"); break;
            default:  System.out.println("Invalid operator");
        }
    }
}
