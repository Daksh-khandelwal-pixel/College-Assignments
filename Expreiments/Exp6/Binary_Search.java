package Expreiments.Exp6;

import java.util.Arrays;
import java.util.Scanner;

public class Binary_Search {
    // For binary search we need an array we won't always have a sorted array so let's sort it first
    public static void main(String[] args) {
        int arr[] = {2,4,5,8,4,6,9,23,45};
        Arrays.sort(arr);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the key");
        int key = sc.nextInt();
        int low = 0, hi = arr.length-1, mid, res =-1;
        while (low<=hi) {
            mid = (low+hi)/2;
            if(arr[mid] == key){
                res = mid; 
                break;
            }else if(arr[mid]<key){
                low = mid +1; // Go right half
            }else{
                hi = mid -1;  // Go left half
            }
        }
         System.out.println(res >= 0 ? "Found at index: " + res : "Not found");
    }
}
