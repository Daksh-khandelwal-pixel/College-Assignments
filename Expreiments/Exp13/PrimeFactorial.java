package Expreiments.Exp13;

// PrimeFactorial.java

class PrimeException extends Exception {
    PrimeException(String msg) { super(msg); }
}

public class PrimeFactorial {

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    static long factorial(int n) throws PrimeException {
        if (isPrime(n))
            throw new PrimeException(n + " is prime – factorial blocked!");
        long f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }

    public static void main(String[] args) {
        int[] nums = {6, 7, 4, 5};
        for (int n : nums) {
            try {
                System.out.println("Factorial(" + n + ") = " + factorial(n));
            } catch (PrimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}