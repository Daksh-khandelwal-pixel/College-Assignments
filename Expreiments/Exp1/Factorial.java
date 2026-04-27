import java.util.*;

public class Factorial{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); // Scanner object created
        System.out.print("Enter the n numbers"); // Asking for till where we want the factorial
        int n = sc.nextInt();
        long fact = 1;
        for(int i =1;i<=n;i++){
            fact*=i;
        }
        System.out.println("Factorial: "+ fact);
    }
}