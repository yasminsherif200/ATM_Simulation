import java.util.Scanner;

public class ATM {
    private CurrentAccount account;
    private Scanner scanner = new Scanner(System.in);
    public void createAccount(){
        System.out.println("-------Creating Account-------");
        int pin;
        double balance;
        while(true){
            try {
            System.out.print("Enter 4-digit PIN: ");
            pin = Integer.parseInt(scanner.nextLine());
            if (pin < 1000 || pin > 9999) {
                System.out.println("PIN must be exactly 4 digits.\n");
                continue;
            }
            break;
            } catch (Exception e) {
                System.out.println("Invalid input! Enter numbers only.\n");
            }
        }

        while (true) {
            try {
            System.out.print("Enter initial balance: ");
            balance = Double.parseDouble(scanner.nextLine());
            if (balance < 0) {
                System.out.println("Balance cannot be negative.\n");
                continue;
            }
            break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.\n");
            } 
        }

        account = new CurrentAccount(1, pin, balance);
        System.out.println("Account created successfully!\n");
    }

    public boolean login(){
        System.out.println("\n-------Login-------");
        while (true) {
            try {
                System.out.print("Enter your PIN: ");
                int pin = Integer.parseInt(scanner.nextLine());
                boolean check = account.authenticate(pin);
                if(check) {
                    System.out.println("Login successfully!\n");
                    return true;
                }
                if (account.isLocked()) {
                System.out.println("Account is locked. Exiting...");
                return false;
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter numbers only.");
            }
        }
    }

    public void showMenu(){
        while (true) {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Transactions");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            int choice;
            choice = scanner.nextInt();
            if(choice == 1){
                System.out.println("Current Balance: " + account.getBalance() + " EGP.");
            }
            else if(choice == 2){
                System.out.print("Enter deposit amount: ");
                double deposit = scanner.nextDouble();
                account.deposit(deposit);
            }
            else if(choice == 3){
                System.out.print("Enter withdrawal amount: ");
                double withdraw = scanner.nextDouble();
                account.withdraw(withdraw);
            }
            else if(choice == 4){
                account.showTransaction();
            }
            else if(choice == 5){
                System.out.println("Thank you for using our ATM.");
                break;
            }
            else{
                System.out.println("Invalid option!");
            }
        }
    }
}