package Expreiments.Exp5; // Always make it like Folder.File(name)

public class Operations {
    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        if (b == 0) {
            System.out.println("Not possible because denomiator is zero");
            return 0;
        } else {
            return a / b;
        }
    }
}
