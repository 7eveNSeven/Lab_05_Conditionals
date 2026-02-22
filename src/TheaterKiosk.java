import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {



        Scanner in = new Scanner(System.in);

        int age;

        final int WRISTBAND_AGE = 21;

        System.out.print("Welcome to the theater! Please enter your age: ");
        age = in.nextInt();

        if (age >= WRISTBAND_AGE) {
            System.out.println("You qualify for a wristband. Enjoy the show!");
        }

        in.close();
    }
}