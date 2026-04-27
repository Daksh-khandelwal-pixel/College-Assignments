package Expreiments.Exp5;


public class Calc {
    public static void main(String[] args) {
        Operations op = new Operations();
        
        System.out.println("Add:      " + op.add(10, 5));
        System.out.println("Subtract: " + op.sub(10, 5));
        System.out.println("Multiply: " + op.mul(10, 5));
        System.out.println("Divide:   " + op.div(10, 5));

    }
}
