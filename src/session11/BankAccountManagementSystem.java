package session11;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class BankAccountManagementSystem {
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    public BankAccountManagementSystem(String accountHolderName, int accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double ammount) {
        if (ammount >= 0)
            balance = balance + ammount;
        else System.out.println("suma introdusa este negativa");
    }

    public void withdraw(double ammount) {
        if (balance - ammount >= 0)
            balance = balance - ammount;
        else System.out.println("suma pe care vretei sa o retrageti este mai mare decat balanta actuala");
    }

    public double getBalance(){
        return balance;
    }

    public void getAccountDetails(){
        System.out.println("Name: " + accountHolderName + " | " +
                "Account Number: " + accountNumber + " | " +
                "Account Balance: " + balance);
    }

}

class MainBank{
    public static void main(String[] args) {
        ArrayList <BankAccountManagementSystem> bank = new ArrayList<>();

        BankAccountManagementSystem p1 = new BankAccountManagementSystem("Gigel", 1, 56789000);
        BankAccountManagementSystem p2 = new BankAccountManagementSystem("Luca", 2, 10000000);
        BankAccountManagementSystem p3 = new BankAccountManagementSystem("Raluca", 3, 765876536);

        p1.deposit(426);
        p2.deposit(2020);
        p3.deposit(8679789);

        bank.add(p1);
        bank.add(p2);
        bank.add(p3);

        for (BankAccountManagementSystem b : bank){
            b.getAccountDetails();
        }

        p1.withdraw(19912000);
        p2.withdraw(120000);
        p3.withdraw(99912000);

        System.out.println("Aftet withdrawls: ");

        for (BankAccountManagementSystem b : bank){
            b.getAccountDetails();
        }

    }
}