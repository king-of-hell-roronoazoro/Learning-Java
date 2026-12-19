/*Challenge: Account -> SavingsAccount

Design a two-level class hierarchy where SavingsAccount inherits from Account.

Parent class (Account): Track a balance using a double field. Support creating an account with a starting balance or defaulting to a zero balance if no starting amount is given. Include a method to add money and a method to check the current balance.
Child class (SavingsAccount): Add an interest rate (double). Support creating a savings account with a starting balance and an interest rate, or with just an interest rate (reusing the parent's default starting balance). Include a method that applies interest to the current balance.
In main: Test creating instances with different constructor combinations, deposit funds, apply interest, and print the resulting balances so you can verify how your constructors and inherited methods work together. */

class Account{
    private double balance;
    Account(){
        this.balance = 0;
    }
    Account(double amount){
        if(amount<0){
            System.out.println("Invalid amount");
            return;
        }
        this.balance = amount;
    }
    void Deposit(double amount){
        if(amount<0){
            System.out.println("Invalid amount");
            return;
        }
        balance += amount;
    }
    void check_balance(){
        System.out.println("Balance in account: " + balance);
    }
    public double getBalance(){
        return balance;
    }
}

class SavingsAccount extends Account{
    double interestRate;
    double interest;
    SavingsAccount(double balance, double interestRate){
        super(balance);
        if(interestRate<=0){
            System.out.println("invalid Interest rate");
            interestRate = 0;
        }
        this.interestRate = interestRate;
    }
    SavingsAccount(double interestRate){
        this(0, interestRate);
    }
    void interest(){
        interest = getBalance() * (interestRate/100);
        Deposit(interest);
    }
}

public class Inheritance6{
    public static void main(String a[]){
        SavingsAccount s1 = new SavingsAccount(5);
        SavingsAccount s2 = new SavingsAccount(20300, 5);
        Account a1 = new Account();
        Account a2 = new Account(20300);
        s1.interest();
        s2.interest();
        s1.check_balance();
        s2.check_balance();
        a1.check_balance();
        a2.check_balance();
    }
}