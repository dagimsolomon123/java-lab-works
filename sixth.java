import java.util.Scanner;

public class sixth {

    public static void gradecalculator(){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the student name:");
        String name = sc.nextLine();

        System.out.print("enter the roll number:");
        String roll = sc.nextLine();

        int[] marks = new int[5];
        int total = 0;

        for(int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject " + (i+1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double percentage = total / 5.0;
        String grade;
        if(percentage >= 90) {
            grade = "A+";
        } else if(percentage >= 80) {
            grade = "A";
        } else if(percentage >= 70) {
            grade = "B";
        } else if(percentage >= 60) {
            grade = "C";
        } else if(percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        
        System.out.println("\n===== Student Result =====");
        System.out.println("Name       : " + name);
        System.out.println("Roll No    : " + roll);
        System.out.println("Total Marks: " + total + " / 500");
        System.out.println("Percentage : " + percentage + "%");
        System.out.println("Grade      : " + grade);

        
    }
    


    public static void main(String[] args) {
        gradecalculator();
    }
}
