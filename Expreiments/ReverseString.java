package Expreiments;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String");
        String word = sc.nextLine();
        StringBuffer Sbuff = new StringBuffer(word);
        Sbuff.reverse();
        System.out.print("Reversed String: "+Sbuff);
        sc.close();
    }
}

