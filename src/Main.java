import accounts.BankAccount;
import accounts.services.IAccountService;
import com.google.inject.Guice;
import com.google.inject.Injector;
import creditCards.CreditCard;
import di.BankModule;
import people.Owner;
import people.services.OwnerService;
import transfers.TransferService;

//     IMPORT TRIDY CURRENCY
import accounts.AccountCurrency;

public class Main {

    public static void main(String[] args) {


        Injector injector = Guice.createInjector(new BankModule());
        App app = injector.getInstance(App.class);
        app.run();  // spousteni classy app




    }





}