import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число");
        int firstNumber = scanner.nextInt();

        System.out.println("Введите второе число");
        int secondNumber = scanner.nextInt();

       int sum = firstNumber + secondNumber;
       int difference = firstNumber - secondNumber;
       int product = firstNumber * secondNumber;
       double quotient = (double) firstNumber / secondNumber;

        System.out.println("Сумма:" + sum);
        System.out.println("Разность:" + difference);
        System.out.println("Умножение:" + product);
        System.out.println("Частное:" + quotient);

        scanner.close();
    }
}