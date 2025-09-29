public class SavingsAccount extends Account {
    private double dailyLimit;
    private double dailyWithdrawn;

    public SavingsAccount(String holder, double balance, double dailyLimit) {
        super(holder, balance);
        this.dailyLimit = dailyLimit;
        this.dailyWithdrawn = 0;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid withdrawal amount.");
        } else if (dailyWithdrawn + amount > dailyLimit) {
            System.out.println("❌ Daily withdrawal limit exceeded! You can withdraw max " + (dailyLimit - dailyWithdrawn) + " today.");
        } else if (amount > getBalance()) {
            System.out.println("❌ Insufficient balance.");
        } else {
            super.withdraw(amount);
            dailyWithdrawn += amount;
        }
    }

    public void resetDailyLimit() {
        dailyWithdrawn = 0;
        System.out.println("🔄 Daily withdrawal limit reset.");
    }
}
