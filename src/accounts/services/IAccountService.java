package accounts.services;

import accounts.AccountCurrency;
import accounts.BankAccount;
import people.Owner;

import java.util.List;

public interface IAccountService {

    public BankAccount createCurrentAccount(Owner owner, double balance, AccountCurrency currency);

    public BankAccount createStudentAccount(Owner owner, double balance, String school, AccountCurrency currency);

    public BankAccount createSavingAccount(Owner owner, double balance, AccountCurrency currency);

    public BankAccount createBusinessAccount(Owner owner, double balance, AccountCurrency currency);

    public List<BankAccount> getAccounts();

}