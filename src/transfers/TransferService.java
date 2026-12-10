package transfers;

import accounts.BusinessAccount;
import accounts.StudentAccount;
import notifiers.Notifier;
import com.google.inject.Inject;

public class TransferService {

    private static final float BUSINESS_ACCOUNT_SUB_FEE = 0.1f;
    private static final float STUDENT_ACCOUNT_LIMIT = -5000;

    private final Notifier notifier;
    private final TransferLoggerService loggerService;
    private final TransactionFactory transactionFactory;


@Inject
    public TransferService(
            Notifier notifier,
            TransferLoggerService loggerService,
            TransactionFactory transactionFactory
    ) {
        this.notifier = notifier;
        this.loggerService = loggerService;
        this.transactionFactory = transactionFactory;
    }

    public void withdraw(Withdraw withdrawObject, double amount) {
        this.notifier.notify("Sub amount is " + amount);

        double newBalance = this.calculateNewBalance(withdrawObject, amount);

        if (newBalance < this.getWithdrawLimit(withdrawObject)) {
            throw new RuntimeException("Withdrawal limit reached");
        }

        withdrawObject.setNewBalance(newBalance);

        Transaction t = transactionFactory.createTransaction("WITHDRAW", amount);
        loggerService.logTransaction(t);
    }


    public void addToBalance(Withdraw withdrawObject, double amount) {
        double newBalance = withdrawObject.getBalance() + amount;

        withdrawObject.setNewBalance(newBalance);

        Transaction transaction =
                transactionFactory.createTransaction("DEPOSIT", amount);
        loggerService.logTransaction(transaction);
    }

        private double calculateNewBalance(Withdraw withdrawObject, double amount) {
        double newBalance = withdrawObject.getBalance() - amount;

        if (withdrawObject instanceof BusinessAccount) {
            newBalance -= amount * BUSINESS_ACCOUNT_SUB_FEE;
        }

        return newBalance;
    }

    private double getWithdrawLimit(Withdraw withdrawObject) {
        if (withdrawObject instanceof StudentAccount) {
            return STUDENT_ACCOUNT_LIMIT;
        }

        return 0;
    }


}