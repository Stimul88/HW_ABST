import bill.Account;
import bill.CreditAccount;
import bill.SimpleAccount;
import bill.SimpleLogger;
import bill.SmartLogger;

public class Main {
    public static void main(String[] args) {

        SimpleAccount simpleAccount = new SimpleAccount();
        CreditAccount creditAccount = new CreditAccount();

        simpleAccount.add( 7500);
        takeBalance(simpleAccount);

        simpleAccount.pay( 9300);
        takeBalance(simpleAccount);

        simpleAccount.transfer( creditAccount,500);
        takeBalance(simpleAccount);
        takeBalance(creditAccount);

        System.out.println("_______");

        creditAccount.add(2000);
        takeBalance(creditAccount);

        creditAccount.pay( 1000);
        takeBalance(creditAccount);

        creditAccount.transfer( simpleAccount,500);
        takeBalance(creditAccount);
        takeBalance(simpleAccount);
    }

    public static void takeBalance(Account account) {
        SimpleLogger simpleLogger = new SimpleLogger();
        SmartLogger smartLogger = new SmartLogger();

        String strLong = Long.toString(account.getBalance());

        simpleLogger.log(strLong);
        smartLogger.log(strLong);
    }
}
