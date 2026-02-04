import java.util.Scanner;

public class Project4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Menu");
        System.out.println("1. Motivational saying");
        System.out.println("2. Funny saying");
        System.out.println("3. Wise saying");
        System.out.println("4. Random saying");
        System.out.print("Enter your choice (1-4): ");

        int choice = input.nextInt();

        System.out.println();

        if (choice == 1) {
            System.out.println("Keep stacking dough");
        }
        else if (choice == 2) {
            System.out.println("What do you call a curious alligator? An investigator.");
        }
        else if (choice == 3) {
            System.out.println("Dear Lord, let your holy angel be with me, that the evil foe may have no power over me. — Capt. Ernest Krause");
        }
        else if (choice == 4) {
            System.out.println("Hey Paul");
        }
        else {
            System.out.println("Invalid choice. Please run the program again and pick 1–4.");
        }

        input.close();
    }
}
