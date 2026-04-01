import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BankCustomer {
    private static int LAST_ID = 20000;
    private final String name;
    private final int id;
    private final List<BankAccount> accounts;

    public BankCustomer(String name, BankAccount... accounts) {
        this.name = name;
        this.id = LAST_ID++;
        this.accounts = (accounts == null || accounts.length == 0) ?
                        new ArrayList<>() : new ArrayList<>(Arrays.asList(accounts));
    }

    public String getName() {
        return name;
    }

    public void addAccount(BankAccount account){
        accounts.add(account);
    }

    public void deposit(int index, double amount){
        if (accounts.size() >= index && index > 0){
            index--;
            accounts.get(index).deposit(amount);
        }
    }

    public void withdrawal(int index, double amount){
        if (accounts.size() >= index && index > 0){
            index--;
            accounts.get(index).withdrawal(amount);
        }
    }

    @Override
    public String toString() {
        return "ID %d: Accounts: %s".formatted(id, accounts);
    }
}
