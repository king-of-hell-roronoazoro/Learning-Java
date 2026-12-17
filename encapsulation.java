/*Make owner and balance private (and consider totalAccounts and interestRate too).
Add getBalance() (returns balance) and getTotalAccounts() (returns totalAccounts)—no setBalance or setTotalAccounts.
Also guard deposit(double amount) so amount <= 0 gets rejected instead of adding zero or negative money.
In main, print holder1.getBalance() instead of touching holder1.balance directly. */

import java.util.*;

class BankAccount{
    static int totalAccounts = 0;
    static double interestRate;
    private String owner;
    private double balance;
    static{
        interestRate = 0.05;
    }
    BankAccount(String owner, double balance){
        this.owner = owner;     // saves owner on THIS specific account
        this.balance = balance; // saves balance on THIS specific account
        totalAccounts++;
    }
    void deposit(double amount){
        if(amount<=0){
            System.out.println("Invalid amount entered.");
            return;
        }
        balance += amount;
    }
    void withdraw(double amount){
        if(balance<=0){
            System.out.println("Transaction failed. \nNo money in the account.");
            return;
        }
        if(amount>balance){
            System.out.println("Amount too large.");
            return;
        }
        balance -= amount;
    }
    static void printBankInfo(){
        System.out.println("Interest rates are: " + interestRate + "\nTotal accounts in bank: " + totalAccounts);
    }
    void printallinfo(){
        printBankInfo();
        System.out.println("Holder name: " + owner + "\nBalance: " + balance);
    }
}

public class encapsulation{
    public static void main(String idk[]){
        BankAccount holder1 = new BankAccount("Karthik", 20300);
        BankAccount holder2 = new BankAccount("Pranav", 0);
        holder1.deposit(700);
        holder1.printallinfo();
        holder2.withdraw(100);
        //BankAccount.printBankInfo(); important line
    }
}