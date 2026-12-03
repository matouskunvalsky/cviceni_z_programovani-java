package accounts;

public enum AccountCurrency {
    CZK(1.0),
    EUR(25.0),
    USD(23.0),
    KPW(0.02);          // severokorejsky won

    private final double czkPerUnit;

    AccountCurrency(double czkPerUnit){
        this.czkPerUnit = czkPerUnit;

    }
// toto dej do service
    public double convert (double amount, AccountCurrency target){
        return amount * czkPerUnit / target.czkPerUnit;
    }
}
