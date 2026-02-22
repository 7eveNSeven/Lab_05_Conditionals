import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);

        String choice;

        System.out.println("=== Party Affiliation ===");
        System.out.println("Enter your party affiliation:");
        System.out.println("  D - Democrat");
        System.out.println("  R - Republican");
        System.out.println("  I - Independent");
        System.out.print("Your choice: ");
        choice = in.nextLine().trim().toUpperCase();

        if (choice.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (choice.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (choice.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("You entered: " + choice + " - You get an Other.");
        }

        in.close();
    }
}