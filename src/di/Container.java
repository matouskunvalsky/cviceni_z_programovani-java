/*
package di;

import accounts.decorators.AccountLoggingService;
import accounts.decorators.AccountLoggingWithTimeService;
import accounts.factories.BankAccountFactory;
import accounts.serialization.BankAccountGsonSerealizationService;
import accounts.serialization.BankAccountSerealization;
import accounts.serialization.BankAccountSerializeFactory;
import accounts.serialization.BankAccountXmlSerealizationService;
import accounts.services.AccountNumberGenerator;
import accounts.services.AccountService;
import accounts.services.IAccountService;
import com.google.gson.Gson;
import notifiers.EmailNotifier;
import notifiers.Notifier;
import people.factories.OwnerFactory;
import people.services.OwnerService;
import transfers.TransactionFactory;
import transfers.TransferLoggerService;
import transfers.TransferService;

public class Container {

    public final Notifier notifier;
    public final OwnerService ownerService;

    public final BankAccountFactory bankAccountFactory;
    public final IAccountService accountService;
    public final IAccountService accountServiceWithLogin;
    public final IAccountService accountServiceWithTimeLogin;
    public final IAccountService accountServiceWithLoginAndTimeLogin;

    public final TransferService transferService;

    public final BankAccountSerealization bankAccountJsonSerializationService;
    public final BankAccountSerealization bankAccountXmlSerializationService;

    public Container() {
        this.notifier = new EmailNotifier();

        OwnerFactory ownerFactory = new OwnerFactory();
        this.ownerService = new OwnerService(ownerFactory);

        AccountNumberGenerator numberGenerator =
                new AccountNumberGenerator("2010");
        this.bankAccountFactory = new BankAccountFactory(numberGenerator);

        this.accountService = new AccountService(this.bankAccountFactory);
        this.accountServiceWithLogin =
                new AccountLoggingService(this.accountService);
        this.accountServiceWithTimeLogin =
                new AccountLoggingWithTimeService(this.accountService);
        this.accountServiceWithLoginAndTimeLogin =
                new AccountLoggingService(this.accountServiceWithTimeLogin);

        TransferLoggerService loggerService = new TransferLoggerService();
        TransactionFactory transactionFactory = new TransactionFactory();
        this.transferService =
                new TransferService(this.notifier, loggerService, transactionFactory);

        BankAccountSerializeFactory serializeFactory =
                new BankAccountSerializeFactory();
        this.bankAccountJsonSerializationService =
                new BankAccountGsonSerealizationService(serializeFactory, new Gson());
        this.bankAccountXmlSerializationService =
                new BankAccountXmlSerealizationService(serializeFactory);
    }
}*/