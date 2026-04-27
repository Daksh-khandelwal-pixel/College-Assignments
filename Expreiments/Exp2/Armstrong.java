package Expreiments.Exp2;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number");
        int n= sc.nextInt();
        int sum=0,temp = n;
        while(temp !=0){
            int rem = temp % 10;
            sum += rem * rem * rem;   // cube of each digit
            temp /= 10;
        }
        if(n ==temp){
            System.out.println("It is a armstrong");

        }else{
            System.out.println("It is not a armstrong");

        }    
    }
}
