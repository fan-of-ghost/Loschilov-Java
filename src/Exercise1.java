public class Exercise1 {
    /*
     * Назначение программы:
     * 1. Сравнение двух целых чисел (a и b)
     *    Вывод: "a > b", "a < b" или "a = b"
     *
     * 2. Выполнение арифметических операций:
     *    - Сложение
     *    - Вычитание
     *    - Умножение
     *    - Деление
     *
     * Все результаты выводятся в консоль.
     */

    public static void calculate(int a, int b) {
        // Сравнение
        String compare = (a > b) ? a + " > " + b :
                         (a < b) ? a + " < " + b :
                          a + " = " + b;
        System.out.println(compare);

        // Операции
        System.out.printf("\n%d + %d = %d\n", a, b, a + b);
        System.out.printf("%d - %d = %d\n", a, b, a - b);
        System.out.printf("%d * %d = %d\n", a, b, a * b);

        if (b != 0) {
            System.out.printf("%d %% %d = %d\n", a, b, a / b);
        } else {
            System.out.printf("%d %% %d = [Ошибка: деление на ноль]\n", a, b);
        }

        if (b != 0) {
            System.out.printf("%d / %d = %d\n", a, b, a / b);
        } else {
            System.out.printf("%d / %d = [Ошибка: деление на ноль]\n", a, b);
        }
    }
}
