package accounts.services;
import accounts.SavingAccount;


public class InterestCalculationService {

    private static final double interest_rate = 0.005;
    private static final double tax_rate = 0.15;

    public double calculateNetInterest(SavingAccount account) {
        double grossInterest = account.getBalance() * interest_rate;
        double tax = grossInterest * tax_rate;
        double netInterest = grossInterest - tax;

        return Math.round(netInterest * 100.0) / 100.0;
    }
}