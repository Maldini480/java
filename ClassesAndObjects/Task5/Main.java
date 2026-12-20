// Task 5 - Bank Account
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // the first number in the input is the starting balance
        BankAccount account = new BankAccount(1, sc.nextInt());

        while (sc.hasNext()) {
            String operation = sc.next();
            int amount = sc.nextInt();

            if (operation.equals("deposit")) {
                account.deposit(amount);
            } else if (operation.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.getBalance());
    }
}
