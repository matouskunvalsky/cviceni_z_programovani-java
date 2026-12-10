package accounts.services;

import accounts.BankAccount;
import accounts.SavingAccount;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import transfers.TransferService;

public class InterestService {

    private final IAccountService accountService;
    private final InterestCalculationService calculationService;
    private final TransferService transferService;

    @Inject
    public InterestService(
            @Named("base") IAccountService accountService,
            InterestCalculationService calculationService,
            TransferService transferService) {
        this.accountService = accountService;
        this.calculationService = calculationService;
        this.transferService = transferService;
    }

    public void applyInterestToSavingAccounts() {
        for (BankAccount account : accountService.getAccounts()) {
            if (account instanceof SavingAccount) {
                SavingAccount savingAccount = (SavingAccount) account;
                double netInterest =
                        calculationService.calculateNetInterest(savingAccount);

                if (netInterest > 0) {
                    transferService.addToBalance(savingAccount, netInterest);
                }
            }
        }
    }
}