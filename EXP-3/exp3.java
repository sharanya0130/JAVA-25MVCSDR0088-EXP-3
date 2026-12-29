class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }
}

class exp3 {
    public static void main(String[] args) {
        BankAccount b = new BankAccount(4000);

        System.out.println("Initial Balance: " + b.getBalance());

        b.setBalance(5000);

        System.out.println("Updated Balance: " + b.getBalance());
    }
}