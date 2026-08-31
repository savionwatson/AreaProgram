import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Calculates the area of a square, circle, or triangle based on user input.
 */
public class AreaProgram {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int option;

    do {
      System.out.print(
          "=== AREA CALCULATOR ===\n"
              + "1. Square\n"
              + "2. Circle\n"
              + "3. Triangle\n"
              + "4. Exit\n");
      System.out.print("Enter the desired option [1-4]: ");
      option = readOption(input);

      if (option == 1) {
        System.out.print("Enter the length of the square: ");
        double length = input.nextDouble();
        System.out.println("The area of the square is: " + (length * length));
      } else if (option == 2) {
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();
        System.out.println("The area of the circle is: " + (Math.PI * radius * radius));
      } else if (option == 3) {
        System.out.print("Enter the base of the triangle: ");
        double base = input.nextDouble();
        System.out.print("Enter the height of the triangle: ");
        double height = input.nextDouble();
        System.out.println("The area of the triangle is: " + (0.5 * base * height));
      } else if (option != 4) {
        System.out.println("Invalid option. Please try again.");
      }

      System.out.println();
    } while (option != 4);

    System.out.println("Exiting the program. Goodbye!");
    input.close();
  }

  /**
   * Reads a valid menu option from the user.
   *
   * @param input the scanner used to read input
   * @return a valid option between 1 and 4
   */
  private static int readOption(Scanner input) {
    while (true) {
      try {
        int value = input.nextInt();
        if (value >= 1 && value <= 4) {
          return value;
        }
        System.out.println("Please enter a number between 1 and 4.");
      } catch (InputMismatchException e) {
        System.out.println("Invalid input. Please enter a number.");
        input.nextLine();
      }
    }
  }
}


