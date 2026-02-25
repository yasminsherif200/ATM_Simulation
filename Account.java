import java.util.ArrayList;

public abstract class Account {
    private int accountNumber;
    private int pin;
    private double balance;
    private boolean isLocked;
    private int attempts;
    private ArrayList<Transaction> transactions;

    public Account(int accountNumber, int pin, double balance){
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        this.isLocked = false;
        this.attempts = 3;
        this.transactions = new ArrayList<>();
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public boolean isLocked(){
        return isLocked;
    }

    public boolean authenticate(int pass){
        if(isLocked){
            System.out.println("Account is Locked");
            return false;
        }

        if(this.pin == pass){
            attempts = 3;
            return true;
        }else{
            attempts--;
            if(attempts == 0){
                isLocked = true;
            }else{
                System.out.println("Wrong Password! Try Again");
                System.out.println("Only " + attempts + " attempts left!");
            }
            return false;   
        }
    }

    protected void addTransaction(String type, double amount){
        transactions.add(new Transaction(type, amount));
    }

    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        addTransaction("Deposit", amount);
        System.out.println("Deposit is done successfully");
        System.out.println("Current Balance: " + balance + " EGP.");
    }

    public double getBalance(){
        return balance;
    }

    public void showTransaction(){
        if(transactions.isEmpty()){
            System.out.println("No transactions found");
        }else{
            for(Transaction t : transactions){
                System.out.println(t.showTransaction());
            }
        }
    }

    protected void reduceBalance(double amount) {
        balance -= amount;
    }

    abstract public boolean withdraw(double amount);
}

