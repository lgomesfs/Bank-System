import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, BankCustomer> bankCustomers = new HashMap<>();
        BankCustomer leonardo = new BankCustomer("Leonardo");
        bankCustomers.putIfAbsent(leonardo.getName(), leonardo);
        BankCustomer diego = new BankCustomer("Diêgo", new BankAccount(
                BankAccount.Type.BUSINESS, 300));
        bankCustomers.putIfAbsent(diego.getName(), diego);
        bankCustomers.forEach((k,v) -> System.out.println(k + ": " + v));
        bankCustomers.get("Leonardo").addAccount(new BankAccount(
                BankAccount.Type.CHECKING, 100));
        bankCustomers.get("Leonardo").addAccount(new BankAccount(
                BankAccount.Type.SAVING, 300.50));
        bankCustomers.get("Diêgo").deposit(1, 500);
        bankCustomers.get("Leonardo").withdrawal(2, 30);
        bankCustomers.forEach((k,v) -> System.out.println(k + ": " + v));
    }
}
