import java.util.Scanner;

public class Diamonds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an odd integer: ");
        int number = scanner.nextInt();

        while ((number % 2 == 0)) {
            System.out.print("You entered an even integer. Please enter an odd integer: ");
            number = scanner.nextInt();
        }

        System.out.println("Here is your diamond!");

        for (int i = 0; i < number; i++) {
            for (int j = 0; j < Math.abs(number / 2 - i); j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < number - 2 * Math.abs(number / 2 - i); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
