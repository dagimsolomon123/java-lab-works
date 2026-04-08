import java.util.Scanner;

public class eleven {

    static double balance = 0;
    static String name;
    static double interestRate = 0.05; 
    static String[] history = new String[100];
    static int index = 0;

    public static void sinqebank(){
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Welcome to Sinqe Bank =====");
            System.out.println("1. Open Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Add Interest");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter your name: ");
                    name = sc.nextLine();
                    balance = 0;
                    addHistory("Account opened for " + name);
                    break;

                case 2:
                    System.out.println("Balance: " + balance);
                    break;

                case 3:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    balance += deposit;
                    addHistory("Deposited: " + deposit);
                    break;

                case 4:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();
                    if(withdraw <= balance){
                        balance -= withdraw;
                        addHistory("Withdrew: " + withdraw);
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 5:
                    double interest = balance * interestRate;
                    balance += interest;
                    addHistory("Interest added: " + interest);
                    break;

                case 6:
                    System.out.println("Transaction History:");
                    for(int i = 0; i < index; i++){
                        System.out.println(history[i]);
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using Sinqe Bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 7);

        sc.close();
    }

    public static void addHistory(String record){
        history[index] = record;
        index++;
    }

    public static void main(String[] args) {
        sinqebank();
    }
}