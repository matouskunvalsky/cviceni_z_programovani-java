//import package di
package di;
import accounts.decorators.AccountLoggingService;
import accounts.decorators.AccountLoggingWithTimeService;
import accounts.serialization.BankAccountGsonSerealizationService;
import accounts.serialization.BankAccountSerealization;
import accounts.serialization.BankAccountSerializeFactory;
import accounts.serialization.BankAccountXmlSerealizationService;
import accounts.services.AccountNumberGenerator;
import accounts.services.AccountService;
import accounts.services.IAccountService;
import com.google.gson.Gson;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import notifiers.EmailNotifier;
import notifiers.Notifier;



public class BankModule extends AbstractModule {


    @Override
    protected void configure() {
        bind(Notifier.class).to(EmailNotifier.class);


    }

    @Provides
    @Singleton
    AccountNumberGenerator provideAccountNumberGenerator() {
        return new AccountNumberGenerator("2010");

    }

    @Provides
    @Singleton
    @Named("base")
    IAccountService provideBaseAccountService(AccountService service) {
        return service;
    }

    @Provides
    @Singleton
    @Named("login")
    IAccountService provideLoginAccountService(
            @Named("base") IAccountService service) {
        return new AccountLoggingService(service);
    }

    @Provides
    @Singleton
    @Named("time")
    IAccountService provideTimeAccountService(
            @Named("base") IAccountService service) {
        return new AccountLoggingWithTimeService(service);
    }

    @Provides
    @Singleton
    @Named("combined")
    IAccountService provideCombinedAccountService(
            @Named("time") IAccountService service) {
        return new AccountLoggingService(service);
    }

    @Provides
    @Singleton
    @Named("json")
    BankAccountSerealization provideJsonSerialization(
            BankAccountSerializeFactory factory, Gson gson) {
        return new BankAccountGsonSerealizationService(factory, gson);
    }

    @Provides
    @Singleton
    @Named("xml")
    BankAccountSerealization provideXmlSerialization(
            BankAccountSerializeFactory factory) {
        return new BankAccountXmlSerealizationService(factory);
    }

}

