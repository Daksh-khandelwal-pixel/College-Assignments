package Expreiments.Exp7;

import java.util.Scanner;

public class CharacterCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The String");
        String word = sc.nextLine();
        System.out.print("Enter The Word Cpunt");
        char character = sc.next().charAt(0);
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i)==character) 
                count++;
        }
        System.out.print("'" + character + "' appears " + count + " times");
    }
}
