import java.util.Scanner;

public class thirteen {

    public static void studentmanagementsystem() {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[100];
        int[] rollNos = new int[100];
        double[] marks = new double[100];
        int count = 0;

        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Statistics");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: 
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    names[count] = sc.nextLine();
                    System.out.print("Enter roll number: ");
                    rollNos[count] = sc.nextInt();
                    System.out.print("Enter marks: ");
                    marks[count] = sc.nextDouble();
                    count++;
                    break;

                case 2: 
                    System.out.println("Student Records:");
                    for (int i = 0; i < count; i++) {
                        System.out.println("Roll No: " + rollNos[i] + ", Name: " + names[i] + ", Marks: " + marks[i]);
                    }
                    break;

                case 3: 
                    System.out.print("Enter roll number to update: ");
                    int r = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (rollNos[i] == r) {
                            sc.nextLine();
                            System.out.print("Enter new name: ");
                            names[i] = sc.nextLine();
                            System.out.print("Enter new marks: ");
                            marks[i] = sc.nextDouble();
                            found = true;
                            System.out.println("Student updated!");
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4: 
                    System.out.print("Enter roll number to delete: ");
                    int del = sc.nextInt();
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (rollNos[i] == del) {
                            for (int j = i; j < count - 1; j++) {
                                rollNos[j] = rollNos[j+1];
                                names[j] = names[j+1];
                                marks[j] = marks[j+1];
                            }
                            count--;
                            found = true;
                            System.out.println("Student deleted!");
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5: 
                    if (count == 0) {
                        System.out.println("No student records!");
                        break;
                    }
                    double total = 0;
                    double max = marks[0];
                    double min = marks[0];
                    for (int i = 0; i < count; i++) {
                        total += marks[i];
                        if (marks[i] > max) max = marks[i];
                        if (marks[i] < min) min = marks[i];
                    }
                    double avg = total / count;
                    System.out.println("Total Students: " + count);
                    System.out.println("Average Marks: " + avg);
                    System.out.println("Highest Marks: " + max);
                    System.out.println("Lowest Marks: " + min);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 6);

        sc.close();
    }

    public static void main(String[] args) {
        studentmanagementsystem();
    }
}