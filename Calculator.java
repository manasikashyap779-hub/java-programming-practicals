import java.util.Scanner;
class Calculator {
    public static void main(String[] arg) {
        int num1, num2, choice;
        Scanner sc = new Scanner(System.in);
        do{
        System.out.print("Enter a First Number:");
        num1 = sc.nextInt();
        System.out.print("Enter a Second Number:");
        num2 = sc.nextInt();
        System.out.println("Enter a Choice:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Addition = " + (num1 + num2));
                break;
            case 2:
                System.out.println("Subtraction = " + (num1 - num2));
                break;
            case 3:
                System.out.println("Multiplication = " + (num1 * num2));
                break;
            case 4:
                if (num2 != 0) {
                    System.out.println("Division = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;
                case 5:
                    System.out.println("Calculator closed");
                    break;
            default:
                System.out.println("Invalid choice\nEnter a valid choice.");
        }
        }while(choice!=5);
        sc.close();
    }
}
