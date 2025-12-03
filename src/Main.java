import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Задание 1
        System.out.println("=== ЗАДАНИЕ 1: Операции с числами ===");
        System.out.print("Введите первое число: ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число: ");
        int b = scanner.nextInt();
        Exercise1.calculate(a, b);

        // Задание 2
        scanner.nextLine(); // Очищаем буфер
        System.out.println("\n=== ЗАДАНИЕ 2: Сравнение строк ===");
        System.out.print("Введите первую строку: ");
        String str1 = scanner.nextLine();
        System.out.print("Введите вторую строку: ");
        String str2 = scanner.nextLine();
        Exercise2.strings(str1, str2);


        // Задание 3
        System.out.println("\nЗадание 3 (без ввода данных):");
        Exercise3.even();

        scanner.close();
        System.out.println("\nПрограмма завершена.");
    }
}