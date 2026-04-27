package Expreiments.Exp4;

// AreaOverload.java
public class MethodOverload {
    // same method name, different parameters = overloading
    double area(double r)                      { return Math.PI * r * r; }     // circle
    double area(double l, double b)            { return l * b; }               // rectangle
    double area(double b, double h, boolean t) { return 0.5 * b * h; }        // triangle

    public static void main(String[] args) {
        MethodOverload a = new MethodOverload();
        System.out.println("Circle area:    " + a.area(5));
        System.out.println("Rectangle area: " + a.area(4, 6));
        System.out.println("Triangle area:  " + a.area(3, 8, true));
    }
}