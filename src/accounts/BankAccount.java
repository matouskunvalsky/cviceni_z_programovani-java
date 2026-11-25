package accounts;

import notifiers.EmailNotifier;
import notifiers.Notifier;
import people.Owner;
import transfers.Withdraw;

import java.util.UUID;



public abstract class BankAccount implements Withdraw {

    private String uuid;

    private String accountNumber; // 2102405518

    private Owner owner;

    protected double balance;

    private String school;

    private AccountCurrency currency;

    public AccountCurrency getCurrency()
    {
        return currency;
    }



    public BankAccount (Owner owner, double balance, AccountCurrency currency)
    {
        this.owner = owner;
        this. balance = balance;
        this.currency = currency;

    }




    public BankAccount(Owner owner) {

        this (owner, 0, AccountCurrency.CZK);
    }

    public BankAccount(Owner owner, double balance) {
        this (owner, balance, AccountCurrency.CZK);
    }

    @Override
    public void setNewBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public double getBalance() {
        return this.balance;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}