import java.util.Scanner;

/*
 * ДЗ №5
 *
 * 1) Написать метод, который меняет 2 элемента массива местами (массив может быть любого ссылочного типа).
 *
 * 2) Создать класс Box с тремя параметризованными типами. Создать 3 коробки с типами String, Integer и Float.
 * Вывести в консоль сумму всех переданных в коробки чисел.
 *
 * 3) Написать метод, который принимает строку от пользователя, и если в этой строке есть число - выбрасывает исключение,
 * выводя пользователю сообщение: “Строка не должна содержать число!”
 */

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Задание 1: Замена элементов массива.");

        // Пример со строками
        String[] words = {"Ява", "Кот", "Пёс", "Листы"};
        printArray(words);
        swap(words, 1, 2); // меняем "Кот" и "Пёс" местами
        printArray(words);

        // Пример с числами
        Integer[] nums = {10, 20, 30, 40};
        printArray(nums);
        swap(nums, 0, 3); // меняем 10 и 40
        printArray(nums);

        System.out.println();
        System.out.println("Задание 2: Box <A, B, C> и сумма чисел.");

        // Создаём
        // В нашей модели A — это String, а числовые — B и C.
        Box<String, Integer, Float> b1 = new Box<>("яблоко", 10, 1.5f);
        Box<String, Integer, Float> b2 = new Box<>("груша", 5, 2.75f);
        Box<String, Integer, Float> b3 = new Box<>("слива", 12, 0.5f);

        // Суммируем все числа
        double total = sumNumbers(b1) + sumNumbers(b2) + sumNumbers(b3);
        System.out.println("Сумма всех чисел = " + total);

        System.out.println();
        System.out.println("Задание 3: Проверка строки на наличие числа.");

        System.out.print("Введите строку: ");
        String input = SC.nextLine();

        try {
            validateNoDigits(input); // будет исключение, если найдёт цифры
            System.out.println("В строке нет чисел.");
        } catch (StringContainsNumberException e) {
            System.out.println(e.getMessage());
        }

        SC.close();
    }

    /* Задание 1 */

    // Замена
    public static <T> void swap(T[] array, int i, int j) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не должен быть null.");
        }
        if (i < 0 || j < 0 || i >= array.length || j >= array.length) {
            throw new IndexOutOfBoundsException("Индексы вне диапазона массива: i=" + i + ", j=" + j);
        }
        if (i == j) {
            return; // ничего менять не нужно
        }
        T tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    // Печать массива
    private static <T> void printArray(T[] arr) {
        System.out.print("[ ");
        for (T v : arr) {
            System.out.print(v + " ");
        }
        System.out.println("]");
    }

    /* Задание 2 */

    // Класс с тремя параметрами типов: A — произвольный, B и C — числовые для удобства суммирования
    static class Box<A, B extends Number, C extends Number> {
        private A first;
        private B second;
        private C third;

        public Box(A first, B second, C third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public A getFirst() { return first; }
        public B getSecond() { return second; }
        public C getThird() { return third; }

        public void setFirst(A first) { this.first = first; }
        public void setSecond(B second) { this.second = second; }
        public void setThird(C third) { this.third = third; }
    }

    // Суммируем числа
    private static double sumNumbers(Box<?, ? extends Number, ? extends Number> box) {
        double a = box.getSecond().doubleValue();
        double b = box.getThird().doubleValue();
        return a + b;
    }

    /* Задание 3 */

    // Исключение
    static class StringContainsNumberException extends Exception {
        public StringContainsNumberException(String message) {
            super(message);
        }
    }

    // Проверяем: если строка содержит хотя бы одну цифру — выводим исключение
    private static void validateNoDigits(String s) throws StringContainsNumberException {
        if (s == null) {
            throw new StringContainsNumberException("Строка не должна содержать число!");
        }
        // ищем цифру
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                throw new StringContainsNumberException("Строка не должна содержать число!");
            }
        }
    }
}