package bill;

public class SimpleAccount extends Account {
    public SimpleAccount() {
        super(10_000);
    }

    @Override
    public boolean add(long amount) {
        balance += amount;
        return true;
    }


    @Override
    public boolean pay(long amount) {
        if(balance >= amount) {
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
