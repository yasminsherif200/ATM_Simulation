public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.createAccount();
        if(atm.login()){
            atm.showMenu();
        }
    }
}
