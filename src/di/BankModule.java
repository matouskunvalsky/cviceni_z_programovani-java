package di;

import com.google.inject.AbstractModule;
import notifiers.EmailNotifier;

public class BankModule extends AbstractModule
{


    @Override
    protected void configure(){
        bind (Notifier.class).to(EmailNotifier.class);


    }
}
