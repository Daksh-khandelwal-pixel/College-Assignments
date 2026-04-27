package Trial_Codes;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Vowel_Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine().toLowerCase();

        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        int count = 0;
        for (Character w :word.toCharArray()) {
            if(vowels.contains(w)){
                count++;
            }
        }
        System.out.println("Words contians "+ count+" times vowels");
        sc.close();
    }
}
