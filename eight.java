import java.util.Scanner;

public class eitht {

    public static void palindromechecker() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose option:");
        System.out.println("1. Check String Palindrome");
        System.out.println("2. Check Number Palindrome");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (choice == 1) {
            System.out.print("Enter a string: ");
            String str = sc.nextLine().replaceAll("\\s", "").toLowerCase(); // remove spaces, ignore case
            String reversed = new StringBuilder(str).reverse().toString();

            if (str.equals(reversed)) {
                System.out.println("String is a palindrome!");
            } else {
                System.out.println("String is NOT a palindrome!");
            }

        } else if (choice == 2) {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            int original = num;
            int reversed = 0;

            while (num != 0) {
                int digit = num % 10;
                reversed = reversed * 10 + digit;
                num /= 10;
            }

            if (original == reversed) {
                System.out.println("Number is a palindrome!");
            } else {
                System.out.println("Number is NOT a palindrome!");
            }

        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }

    public static void main(String[] args) {
        palindromechecker();
    }
}