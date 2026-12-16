/*Capstone Challenge: BankAccount
Create a BankAccount class with:
A static int totalAccounts counter and a static double interestRate initialized in a static block (say 0.05).
A constructor BankAccount(String owner, double balance) that sets instance fields owner and balance, and increments totalAccounts.
A non-static method void deposit(double amount) that adds to balance.
A static method static void printBankInfo() that prints interestRate and totalAccounts (and try calling a non-static method inside it to see what fails).
In main, create 2 accounts, call deposit(...) on one, and call printBankInfo(). */

import java.util.*;

class BankAccount{
    static int totalAccounts = 0;
    static double interestRate;
    String owner;
    double balance;
    static{
        interestRate = 0.05;
    }
    BankAccount(String owner, double balance){
        this.owner = owner;     // saves owner on THIS specific account
        this.balance = balance; // saves balance on THIS specific account
        totalAccounts++;
    }
    void deposit(double amount){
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

public class static_keyword4{
    public static void main(String idk[]){
        BankAccount holder1 = new BankAccount("Karthik", 20300);
        BankAccount holder2 = new BankAccount("Pranav", 0);
        holder1.deposit(700);
        holder1.printallinfo();
        holder2.withdraw(100);
        //BankAccount.printBankInfo(); important line
    }
}