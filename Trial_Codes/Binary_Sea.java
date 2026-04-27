package Trial_Codes;

import java.util.Arrays;
import java.util.Scanner;

public class Binary_Sea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num[] = {710,4,5,6,7,8,9,};
        Arrays.sort(num); // Bianry search won't work if the number aren't sorted
        System.out.println("Which number you wanna search?");
        int key = sc.nextInt();

        // For binary search we need start middle and end and compare middle with the key
        int start = 0, end = num.length - 1 , res = -1; // -1 acts like a flag that is condition not met
        // We keep going till start <= end
        // Start
        while(start<=end){
            int middle = (start + end)/2;
            if(num[middle] == key){
                res = middle;
                break;
            }else if(num[middle] < key){
                start = middle+1; // Move the start pointer to the right of middle
            }else{
                end = middle-1;   // Move the end pointer to the left of middle
            }
        }
        System.out.println(res >= 0 ? "Found at index: " + res : "Not found");
        sc.close();
    }
}
