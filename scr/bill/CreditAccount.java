package bill;

public class CreditAccount extends Account {
    int limit = -10_000;
    public CreditAccount() {
        super(-3_000);
    }

    @Override
    public boolean add(long amount) {
        if (amount <= Math.abs(balance)) {
            balance += amount;
            return true;
        }
        return false;
    }

    @Override
    public boolean  pay(long amount) {
        if(amount <= Math.abs(limit)) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public boolean transfer(Account account, long amount) {
        if(pay(amount)) {
            account.add(amount);
            return true;
        }
        return false;
    }
}
