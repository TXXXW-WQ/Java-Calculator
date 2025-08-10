import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("最初の数字を入力してください。:");
        double num1 = scanner.nextDouble();

        System.out.print("演算子を入力してください。:");

        String operator = scanner.next();

        System.out.print("次の数字を入力してください。:");
        double num2 = scanner.nextDouble();

        double result = switch (operator) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> num1 / num2;
            default -> {
                System.out.print("無効な演算子です。");
                yield 0;
            }
        };

        System.out.println("結果:" + result);

        scanner.close();
    }
}
