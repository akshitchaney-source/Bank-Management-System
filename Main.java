import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer Money");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {
               case 1:
                System.out.print("Enter Acc No: ");
                int accNo = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Balance: ");
                double bal = sc.nextDouble();

                System.out.print("Enter Username: ");
                String user = sc.next();

                System.out.print("Enter Password: ");
                String pass = sc.next();

                bank.createAccount(accNo, name, bal, user, pass);
                break;

                case 2:
                    System.out.print("Enter Acc No: ");
                    int dAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    bank.deposit(dAcc, amt);
                    break;

                case 3:
                    System.out.print("Enter Acc No: ");
                    int wAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double wAmt = sc.nextDouble();

                    bank.withdraw(wAcc, wAmt);
                    break;
                case 4:
                    System.out.print("Enter Acc No: ");
                    int cAcc = sc.nextInt();

                    bank.checkBalance(cAcc);
                    break;

               case 5:
                    System.out.print("Enter Sender Acc No: ");
                    int from = sc.nextInt();

                    System.out.print("Enter Receiver Acc No: ");
                    int to = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amtT = sc.nextDouble();

                    bank.transfer(from, to, amtT);
                    break;

                    case 6:
                    System.exit(0);
            }
        }
    }
}