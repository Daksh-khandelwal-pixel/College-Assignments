package Trial_Codes;

import java.util.Scanner;

public class ChaCount {
    // So we wanna count a character 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A String");
        String word = sc.nextLine(); 
        // The reason we used next line is to regisrter the content even afetr spaces
        System.out.println("Enter A Character");
        char character = sc.next().charAt(0);
        int count =0; 
        for (int i = 0; i < word.length(); i++) {
            if(word.charAt(i)==character){
                count++; // increment the shit
            }
        }
        System.out.println("Character: "+ character + " is repeated " +count);
        sc.close();
    }
}
