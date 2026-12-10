package accounts.services;

import accounts.AccountCurrency;
import accounts.BankAccount;
import accounts.factories.BankAccountFactory;
import people.Owner;

import java.util.ArrayList;
import java.util.List;

import com.google.inject.Singleton;

import com.google.inject.Inject;

@Singleton
public class AccountService implements IAccountService {

    private final List<BankAccount> accounts = new ArrayList<>();
    private final BankAccountFactory accountFactory;


    @Inject
    public AccountService(BankAccountFactory accountFactory) {
        this.accountFactory = accountFactory;
    }

    @Override
    public BankAccount createCurrentAccount(
            Owner owner, double balance, AccountCurrency currency) {
        BankAccount bankAccount =
                accountFactory.createCurrentAccount(owner, balance, currency);
        accounts.add(bankAccount);
        return bankAccount;
    }

    @Override
    public BankAccount createStudentAccount(
            Owner owner, double balance, String school, AccountCurrency currency) {
        BankAccount bankAccount =
                accountFactory.createStudentAccount(owner, balance, school, currency);
        accounts.add(bankAccount);
        return bankAccount;
    }

    @Override
    public BankAccount createSavingAccount(
            Owner owner, double balance, AccountCurrency currency) {
        BankAccount bankAccount =
                accountFactory.createSavingAccount(owner, balance, currency);
        accounts.add(bankAccount);
        return bankAccount;
    }

    @Override
    public BankAccount createBusinessAccount(
            Owner owner, double balance, AccountCurrency currency) {
        BankAccount bankAccount =
                accountFactory.createBusinessAccount(owner, balance, currency);
        accounts.add(bankAccount);
        return bankAccount;
    }

    @Override
    public List<BankAccount> getAccounts() {
        return accounts;
    }
}