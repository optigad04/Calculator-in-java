import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Input an operator(+,-,*,/): ");
        char operator = scanner.next().charAt(0);

        System.out.println("Input second number: ");
        double num2 = scanner.nextDouble();

        double answer;

        switch (operator) {
            case '+':
                answer = num1 + num2;
                System.out.println("The answer is: " + answer);
                break;
        
        case '-':
                answer = num1 - num2;
                System.out.println("The answer is: " + answer);
                break;        

        case '/':
            if (num2 == 0){
                System.out.println("ERROR: Undefined");
                return;
            }
                answer = num1 / num2;
                System.out.println("The answer is: " + answer);
                break;

        case '*':
                answer = num1 * num2;
                System.out.println("The answer is: " + answer);
                break;

        default:
            System.out.println("ERROR: Invalid operator");
            break;
        }
    }
}