import accounts.AccountCurrency;
import accounts.BankAccount;
import accounts.StudentAccount;
import accounts.serialization.BankAccountSerealization;
import accounts.services.IAccountService;
import accounts.services.InterestService;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import creditCards.CreditCard;
import people.Owner;
import people.services.OwnerService;
import transfers.TransferService;

public class App {

    private final OwnerService ownerService;
    private final TransferService transferService;
    private final IAccountService accountService;
    private final IAccountService accountServiceWithLogin;
    private final IAccountService accountServiceWithTimeLogin;
    private final IAccountService accountServiceWithLoginAndTimeLogin;
    private final BankAccountSerealization bankAccountJsonSerializationService;
    private final BankAccountSerealization bankAccountXmlSerializationService;
    private final InterestService interestService;

    @Inject
    public App(
            OwnerService ownerService,
            TransferService transferService,
            @Named("base") IAccountService accountService,
            @Named("login") IAccountService accountServiceWithLogin,
            @Named("time") IAccountService accountServiceWithTimeLogin,
            @Named("combined") IAccountService accountServiceWithLoginAndTimeLogin,
            @Named("json") BankAccountSerealization bankAccountJsonSerializationService,
            @Named("xml") BankAccountSerealization bankAccountXmlSerializationService,
            InterestService interestService) {
        this.ownerService = ownerService;
        this.transferService = transferService;
        this.accountService = accountService;
        this.accountServiceWithLogin = accountServiceWithLogin;
        this.accountServiceWithTimeLogin = accountServiceWithTimeLogin;
        this.accountServiceWithLoginAndTimeLogin = accountServiceWithLoginAndTimeLogin;
        this.bankAccountJsonSerializationService = bankAccountJsonSerializationService;
        this.bankAccountXmlSerializationService = bankAccountXmlSerializationService;
        this.interestService = interestService;
    }

    public void run() {
        Owner owner = ownerService.createOwner("Matous", "Kunvalsky");

        System.out.println("ORIGINAL");
        BankAccount bankAccount = accountService.createCurrentAccount(
                owner, 1000, AccountCurrency.CZK);
        System.out.println("---");

        System.out.println("LOGGING");
        accountServiceWithLogin.createSavingAccount(
                owner, 1000, AccountCurrency.EUR);
        System.out.println("---");

        System.out.println("LOGGING WITH TIME");
        accountServiceWithTimeLogin.createBusinessAccount(
                owner, 1000, AccountCurrency.USD);
        System.out.println("---");

        System.out.println("LOGGING AND LOGGING WITH TIME");
        accountServiceWithLoginAndTimeLogin.createStudentAccount(
                owner, 100, "Delta", AccountCurrency.CZK);
        System.out.println("---");

        for (BankAccount account : accountService.getAccounts()) {
            printAccountBalance(account, AccountCurrency.EUR);
            printAccountBalance(account, AccountCurrency.KPW);

            if (account instanceof StudentAccount) {
                StudentAccount studentAccount = (StudentAccount) account;
                System.out.println("Škola: " + studentAccount.getSchool());
            }
        }

        System.out.println(bankAccountJsonSerializationService.serialize(bankAccount));
        System.out.println(bankAccountJsonSerializationService.serializeAll(
                accountService.getAccounts()));

        System.out.println(bankAccountXmlSerializationService.serialize(bankAccount));
        System.out.println(bankAccountXmlSerializationService.serializeAll(
                accountService.getAccounts()));

        try {
            transferService.withdraw(bankAccount, 100);
            System.out.println("Zůstatek po výběru: " + bankAccount.getBalance());

            CreditCard creditCard = new CreditCard(owner, 500);
            transferService.withdraw(creditCard, 100);
        } catch (RuntimeException e) {
            System.out.println("Chyba: " + e.getMessage());
        }

        while (true) {
            interestService.applyInterestToSavingAccounts();

            try {
                Thread.sleep(60_000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private static void printAccountBalance(BankAccount account, AccountCurrency displayCurrency) {
        System.out.println("Číslo účtu: " + account.getAccountNumber());
        System.out.printf("Zůstatek: %.2f %s%n",
                account.getBalance(), account.getCurrency());

        double converted = account.getCurrency()
                .convert(account.getBalance(), displayCurrency);

        System.out.printf("Přepočet: %.2f %s%n%n",
                converted, displayCurrency);
    }
}