package Expreiments.Exp4;

public class ConstructorOverload {
    double l,b,h;
    
    ConstructorOverload(){
        l=b=h=1;
    }
    
    ConstructorOverload(double l){
        this.l = l;
        b=h=1;
    }

    ConstructorOverload(double l, double b, double h){
        this.l = l;
        this.b = b;
        this.h = h;
    }

    double CalVol(){
        return l*b*h;
    }

    public static void main(String[] args) {
        ConstructorOverload C1 = new ConstructorOverload();
        ConstructorOverload C2 = new ConstructorOverload(5);
        ConstructorOverload C3 = new ConstructorOverload(7,5,4);

        System.out.println("Vol1: " + C1.CalVol()); // 1.0
        System.out.println("Vol2: " + C2.CalVol()); // 27.0
        System.out.println("Vol3: " + C3.CalVol()); // 24.0

    }
}
