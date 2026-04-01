public class BankAccount {

    public enum Type{
        CHECKING, SAVING, BUSINESS;
    }

    private final Type type;
    private double balance;

    public BankAccount(Type type, double balance) {
        this.type = type;
        if (balance < 0){
            balance = 0;
        }
        this.balance = balance;
    }

    public void deposit(double value){
        if (value > 0){
            balance += value;
        }
    }

    public void withdrawal(double value){
        if (value <= balance){
            balance -= value;
        }
    }

    @Override
    public String toString() {
        return "%c%s: $%.2f".formatted(type.name().charAt(0),
                type.name().substring(1), balance);
    }

}
