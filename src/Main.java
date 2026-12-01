import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 1;
        boolean isLoggin = false;
        while (choice <= 3) {
            System.out.println("Enter your password");
            String pass = input.nextLine();
            if (pass.equals("1234")) {
                System.out.println("you are loggin");
                isLoggin = true;
                break;
            } else {
                System.out.println("your pass uncorrect");
                choice++;
            }
            if (choice == 4) {
                System.out.println("your account has blocked");
                break;
            }
        }
        if (isLoggin) {
            double balance = 2500.75;
            double deposit = 0;
            double withdraw = 0;
            int option;
            do {
                System.out.println("check balance");
                System.out.println("deposit");
                System.out.println("3-withdraw");
                System.out.println("4-show account status");
                System.out.println("5-exit");
                System.out.println("enter your option");
                option = input.nextInt();
                switch (option) {
                    case 1:
                        System.out.println("1-check balance" + balance);

                        break;
                    case 2:
                        System.out.println("2-deposit");
                        System.out.println("enter your amount deposit");
                        deposit = input.nextDouble();
                        if (deposit > 0) {
                            balance += deposit;
                            System.out.println("your new balance is: " + balance);
                        } else {
                            System.out.println("invalid amount");
                        }
                        break;

                    case 3:
                        System.out.println("3-withdraw");
                        System.out.println("enter your amount withdraw ");
                        withdraw = input.nextDouble();
                        if (withdraw <= balance && withdraw > 0) {
                            balance -= withdraw;
                            System.out.println("your new balance is: " + balance);
                        } else {
                            System.out.println("you dont have balance");
                        }
                        break;

                    case 4:
                        System.out.println("4-show account status");
                        System.out.println("your Balance is: " + balance);
                        break;
                    case 5:
                        System.out.println("5-exit");
                        break;
                    default:
                        System.out.println("invalid number");
                        break;
                }

            } while (option != 5);
        }
    }
}