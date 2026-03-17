import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        int number1 = 50;
        int number2 = 10;
        int result = 0;
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Add");
            System.out.println("2. Multiply");
            System.out.println("3. Subtract");
            System.out.println("0. Exit");
            System.out.print("Please choose (Number): ");

            choice = sc.nextInt();

            // switch (choice) {
            //     case 1:
            //         result = number1 + number2;
            //         break;
            //     case 2:
            //         result = number1 * number2;
            //         break;
            //     case 3:
            //         result = number1 - number2;
            //         break;
            //     default:
            //        result = 0;
            // }
            result = switch (choice) {
                case 1 -> number1 + number2;
                case 2 -> number1 * number2;
                case 3 -> number1 - number2;
                default -> 0;
            };

            if (choice != 0) {
                System.out.println("Result: " + result);
            }

        } while (choice != 0);

        sc.close();
    }
}
