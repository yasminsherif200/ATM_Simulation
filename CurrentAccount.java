public class CurrentAccount extends Account{
    public CurrentAccount(int accountNumber, int pin, double balance){
        super(accountNumber, pin, balance);
    }
     
    @Override
    public boolean withdraw(double amount){
        if(amount <= 0){
            System.out.println("Invalid withdrawal amount.");
            return false;
        }
        if(getBalance() >= amount){
            reduceBalance(amount);
            addTransaction("Withdrawl", amount);
            System.out.println("Withdrawal is done successfully.");
            System.out.println("Current Balance: " + getBalance() + " EGP.");
            return true;
        }else{
            System.out.println("No Enough balance.");
            return false;
        }
        
    }
}
