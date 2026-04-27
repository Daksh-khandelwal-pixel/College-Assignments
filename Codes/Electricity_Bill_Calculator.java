package Codes;
import java.util.*;
class ElectricityBill {
    public String consumerName;
    public int unitsConsumed;

    public ElectricityBill(String consumerName,int unitsConsumed){
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    public double Calculate_Electro(){
        double amount = 0;
        if(unitsConsumed <=100){
            amount =unitsConsumed*5;
        }else if(unitsConsumed <=200){
            amount = unitsConsumed*7;
        }else if(unitsConsumed <=300){
            amount = unitsConsumed*8;
        }else{
            amount = unitsConsumed*10;
        }
        return amount;
    }

    
    public void display_Bill(){
        System.out.println("Consumer name: "+ consumerName);
        System.out.println("Units consumed: "+ unitsConsumed);
        System.out.println("Total amount depending on units consumed: "+ Calculate_Electro());
    }
}


public class Electricity_Bill_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter consumer name");
        String name = sc.nextLine();
        System.out.println("Enter units consumed");
        int unit = sc.nextInt();

        ElectricityBill bill = new ElectricityBill(name, unit);
        bill.display_Bill();

    }
}
