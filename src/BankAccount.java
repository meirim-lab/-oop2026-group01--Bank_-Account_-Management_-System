public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;
    private double withdrawalLimit;
    private static int idGenerator = 1;

    public BankAccount() {
        accountId = idGenerator++;
        ownerName = "Unknown";
        balance = 0;
        withdrawalLimit = 5000;
    }

    public BankAccount(String ownerName, double balance, double withdrawalLimit) {
        this();
        setOwnerName(ownerName);
        setWithdrawalLimit(withdrawalLimit);
        this.balance = 0;
        if (balance >= 0 && Double.isFinite(balance)) {
            this.balance = balance;
        }
    }

    public int getAccountId() {
        return accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public double getWithdrawalLimit() {
        return withdrawalLimit;
    }

    public void setOwnerName(String value) {
        if (value != null && !value.trim().isEmpty()) {
            this.ownerName = value;
        }
    }

    public void setWithdrawalLimit(double value) {
        if (value > 0 && Double.isFinite(value)) {
            withdrawalLimit = value;
        }
    }

    private boolean isValidAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(balance + amount)) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (!isValidAmount(amount) || amount > balance || amount > withdrawalLimit) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "ID: " + accountId
                + ", Name: " + ownerName
                + ", State: " + balance
                + ", Limit: " + withdrawalLimit;
    }
}