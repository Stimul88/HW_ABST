package bill;

public abstract class Account{
    long amount;
    long balance;

    public Account (long balance) {
        this.balance = balance;
    }

    public abstract boolean add(long amount);

    public abstract boolean pay(long amount);

    public abstract boolean transfer(Account account, long amount);

    public long getBalance() {
        return balance;
    }
}
