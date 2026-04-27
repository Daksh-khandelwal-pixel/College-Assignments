package Expreiments.Exp7;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class VowelCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The String");
        String word = sc.nextLine().toLowerCase();
 
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        
        int count = 0;
        for(char c : word.toCharArray()) {
            // 2. HashSet is much faster than string searching for large data
            if(vowels.contains(c))
                count++;
        }
        System.out.print("Vowel count: " + count);
    }
}

