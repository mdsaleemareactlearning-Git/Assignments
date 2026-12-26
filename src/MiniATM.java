import java.util.Scanner;

public class MiniATM {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double balance = 5000.00;
        int sucssTrns = 0;
        int CURRENT_PIN = 7786;
        int attempts = 0;
        boolean isAuthenticate = false;

        while (attempts < 3) {
            System.out.println("Enter the Pin Number");
            int enteredPin = in.nextInt();
            attempts++;
            if (enteredPin == CURRENT_PIN) {
                isAuthenticate = true;
                break;
            } else {
                int remaining = 3 - attempts;
                if (remaining > 0) {
                    System.out.println("Entered Wrong Pin Please Check!!" + remaining + "attempts Left");
                }
            }

        }
        if (!isAuthenticate) {
            System.out.println("Reached Maximum attempts, Account Locked");
            in.close();
            return;
        }
        System.out.println("Login Successful!!");

        int choice;
        do {
            System.out.println("Choose Transactions");
            System.out.println("1.DEPOSIT AMOUNT");
            System.out.println("2.WITHDRAW AMOUNT");
            System.out.println("3.BALANCE INQUIRY");
            System.out.println("4.EXIT");
            System.out.println("Pls Enter your Choice");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Deposit amount");
                    double depositAmount = in.nextDouble();
                    if (depositAmount <= 0) {
                        System.out.println("Invalid amount!!, Deposit should be greater than 0");
                    } else {
                        balance += depositAmount;
                        sucssTrns++;
                        System.out.println("Deposited Amount : "+depositAmount+" Current balance:"+balance);
                    }
                    break;

                case 2:
                    System.out.println("Enter Withdrawal amount");
                    double withdrawamnt = in.nextDouble();
                    if (withdrawamnt <= 0) {
                        System.out.println("Invalid Amount!! pls check");
                    } else if (withdrawamnt > balance){
                        System.out.println("Insufficient Balance");
                    }
                    else{
                        balance-=withdrawamnt;
                        sucssTrns++;
                        System.out.println("Withdrawn Successful , Current balance:"+balance);
                    }
                    break;

                case 3:
                    System.out.println("Available Balance:"+balance);
                    break;
                case 4:
                    System.out.println("Exit Transcations");
                    System.out.println("Successful Transactions"+sucssTrns);
                    break;
                default:
                    System.out.println("Please Enter Valid Choice");

            }
        }while (choice !=4);
        in.close();
    }
}