// BankAccount.java

import java.util.Scanner;

class BankAccount {
    String name;
    int accNo;
    String type;
    double balance;

    // i) Assign initial values
    public BankAccount(String name, int accNo, String type, double balance){
        this.name = name;
        this.accNo = accNo;
        this.type = type;
        this.balance = balance;
    }

    void deposit(double amount){
        balance +=amount;
        System.out.println("Amoount deposited: "+amount);
        System.out.println("Balance: "+balance);
    }

    void withdraw(double amount){
        balance -=amount;
        System.out.println("Amount Withdraw: "+ amount);
        System.out.println("Balance: "+balance);
    }

    void display(){
        System.out.println("Account name: "+name);
        System.out.println("Account number: "+accNo);
        System.out.println("Account Type: "+type);
        System.out.println("Balance: "+balance);
    }
}

public class InnerBankAccount {
    public static void main(String[] args) {
        BankAccount BA = new BankAccount("Daksh", 252, "savings", 100);
        BA.deposit(100);
        BA.withdraw(200);
        BA.display();
        
    }
    
}