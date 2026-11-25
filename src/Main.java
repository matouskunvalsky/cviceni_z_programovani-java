import accounts.BankAccount;
import accounts.services.IAccountService;
import creditCards.CreditCard;
import people.Owner;
import people.services.OwnerService;
import transfers.TransferService;

//     IMPORT TRIDY CURRENCY
import accounts.AccountCurrency;

public class Main {

    public static void main(String[] args) {
        Container container = new Container();

        OwnerService ownerService = container.getOwnerService();
        IAccountService accountService = container.getAccountService();
        TransferService transferService = container.getTransferService();

        Owner owner = ownerService.createOwner("Matous", "Kunvalsky");

        BankAccount bankAccount =
                accountService.createCurrentAccount(owner, 1000, AccountCurrency.CZK);

        BankAccount studentAccount =
                accountService.createStudentAccount(owner, 100, "DELTA", AccountCurrency.EUR);

        transferService.withdraw(bankAccount, 500);
        transferService.addToBalance(bankAccount, 300);

        AccountCurrency displayCurrency = AccountCurrency.EUR;

        printAccountBalance(bankAccount, displayCurrency);
        printAccountBalance(studentAccount, displayCurrency);

        CreditCard creditCard = new CreditCard(owner, 500);
        transferService.withdraw(creditCard, 100);
    }

    private static void printAccountBalance(
            BankAccount account, AccountCurrency displayCurrency) {
        System.out.println("Číslo účtu: " + account.getAccountNumber());
        System.out.printf("Zůstatek: %.2f %s%n",
                account.getBalance(), account.getCurrency());

        double converted = account.getCurrency()
                .convert(account.getBalance(), displayCurrency);

        System.out.printf("Přepočet: %.2f %s%n%n",
                converted, displayCurrency);
    }
}