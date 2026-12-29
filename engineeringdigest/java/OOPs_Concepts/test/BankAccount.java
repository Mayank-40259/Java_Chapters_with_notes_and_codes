package com.engineeringdigest.java.OOPs_Concepts.test;

public class BankAccount{

    private long accountNumber;
    private double balance;

    public double getBalance() {
        return balance;

    }

    public void setBalance(double balance) {
        this.balance = balance;

    }

    public long getAccountNumber() {
        return accountNumber;

    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;

    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            //when we write balance so all total amount of my account is printed.
            System.out.println("Deposited : " +amount);
            System.out.println("total balance in your account is :" +balance);

        }

    }
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew : " +amount);
            System.out.println("Total balance in your account after withdrawing  : " +balance);

        }
        else{
            System.out.println("Invalid amount or Insufficient balance");

        }
        //methods ko public kr diya hai anywhere accessible.
        // both method deposit() and withdraw() ||-->same works as-->|| setBalance and getBalance respectively.
    }
//in class we have two things properties(variables) and behaviours(methods). and also

    static void main(String[] args){

        BankAccount bankAccount = new BankAccount();
        bankAccount.setAccountNumber(32323);
        bankAccount.deposit(-10);
        bankAccount.withdraw(10);
        bankAccount.deposit(100);
        bankAccount.withdraw(10);
        //bankAccount.getAccountNumber();
        System.out.println(bankAccount.getBalance());

    }

}
