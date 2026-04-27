package Trial_Codes;

import java.util.Scanner;

public class Reverse_Str {
    public static void main(String[] args) {
        // It is reverse string and we basically use Stringbuilder no thread safety
        Scanner sc = new Scanner(System.in);    
        System.out.println("Enter your string");
        String word = sc.nextLine();
        StringBuilder Sbuild = new StringBuilder(word); // We passed down the word we wanna make Dynamic
        // Sbuild = sc.nextLine();
        Sbuild.reverse();
        System.out.println("Reversed: "+Sbuild);
        sc.close();
    }
}
