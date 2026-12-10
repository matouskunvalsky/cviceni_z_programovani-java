package accounts.factories;

import accounts.AccountCurrency;
import accounts.BankAccount;
import accounts.BusinessAccount;
import accounts.CurrentAccount;
import accounts.SavingAccount;
import accounts.StudentAccount;
import accounts.services.AccountNumberGenerator;
import people.Owner;

import java.util.UUID;

import com.google.inject.Inject;

public class BankAccountFactory {

    private final AccountNumberGenerator numberGenerator;

    @Inject
    public BankAccountFactory (AccountNumberGenerator numberGenerator)
    {
        this.numberGenerator = numberGenerator;
    }

   // public BankAccountFactory(AccountNumberGenerator numberGenerator) {
     //   this.numberGenerator = numberGenerator;
  //  }

    public BankAccount createCurrentAccount(
            Owner owner, double balance, AccountCurrency currency) {
        CurrentAccount account = new CurrentAccount(owner, balance, currency);
        account.setUuid(UUID.randomUUID().toString());
        account.setAccountNumber(numberGenerator.generate());
        return account;
    }

    public BankAccount createStudentAccount(
            Owner owner, double balance, String school, AccountCurrency currency) {
        StudentAccount account = new StudentAccount(owner, balance, school, currency);
        account.setUuid(UUID.randomUUID().toString());
        account.setAccountNumber(numberGenerator.generate());
        return account;
    }

    public BankAccount createSavingAccount(
            Owner owner, double balance, AccountCurrency currency) {
        SavingAccount account = new SavingAccount(owner, balance, currency);
        account.setUuid(UUID.randomUUID().toString());
        account.setAccountNumber(numberGenerator.generate());
        return account;
    }

    public BankAccount createBusinessAccount(
            Owner owner, double balance, AccountCurrency currency) {
        BusinessAccount account = new BusinessAccount(owner, balance, currency);
        account.setUuid(UUID.randomUUID().toString());
        account.setAccountNumber(numberGenerator.generate());
        return account;
    }


}