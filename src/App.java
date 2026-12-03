import accounts.AccountCurrency;
import accounts.BankAccount;
import accounts.InterestPoint;
import accounts.StudentAccount;
import accounts.serialization.BankAccountSerealization;
import com.google.inject.Inject;
import creditCards.CreditCard;
import di.Container;
import di.ContainerFactory;
import people.Owner;

public class App {

   @Inject
   private OwnerService ownerService

    public void run() {
        Container container = new Container();
        Owner owner = container.ownerService.createOwner("Matous", "Kunvalsky");



        System.out.println("ORIGINAL");
        BankAccount bankAccount = container.accountService.createCurrentAccount(
                owner, 1000, AccountCurrency.CZK);
        System.out.println("---");

        System.out.println("LOGGING");
        container.accountServiceWithLogin.createSavingAccount(
                owner, 1000, AccountCurrency.EUR);
        System.out.println("---");

        System.out.println("LOGGING WITH TIME");
        container.accountServiceWithTimeLogin.createBusinessAccount(
                owner, 1000, AccountCurrency.USD);
        System.out.println("---");

        System.out.println("LOGGING AND LOGGING WITH TIME");
        container.accountServiceWithLoginAndTimeLogin.createStudentAccount(
                owner, 100, "Delta", AccountCurrency.CZK);
        System.out.println("---");

        for (BankAccount account : container.accountService.getAccounts()) {
            if (account instanceof InterestPoint) {
                ((InterestPoint) account).calculateInterest();
            }

            printAccountBalance(account, AccountCurrency.EUR);
            printAccountBalance_2(account, AccountCurrency.KPW);

            if (account instanceof StudentAccount) {
                StudentAccount studentAccount = (StudentAccount) account;
                System.out.println("Škola: " + studentAccount.getSchool());
            }
        }

        BankAccountSerealization jsonSerialization =
                container.bankAccountJsonSerializationService;
        BankAccountSerealization xmlSerialization =
                container.bankAccountXmlSerializationService;

        System.out.println(jsonSerialization.serialize(bankAccount));
        System.out.println(jsonSerialization.serializeAll(
                container.accountService.getAccounts()));

        System.out.println(xmlSerialization.serialize(bankAccount));
        System.out.println(xmlSerialization.serializeAll(
                container.accountService.getAccounts()));

        try {
            container.transferService.withdraw(bankAccount, 100);
            System.out.println("Zůstatek po výběru: " + bankAccount.getBalance());

            CreditCard creditCard = new CreditCard(owner, 500);
            container.transferService.withdraw(creditCard, 100);
        } catch (RuntimeException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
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

    private static void printAccountBalance_2(BankAccount account, AccountCurrency displayCurrency)
    {
        System.out.println("Číslo účtu: " + account.getAccountNumber());
        System.out.printf("Zůstatek: %.2f %s%n",
                account.getBalance(), account.getCurrency());

        double converted = account.getCurrency()
                .convert(account.getBalance(), displayCurrency);

        System.out.printf("Přepočet: %.2f %s%n%n",
                converted, displayCurrency);
    }
}