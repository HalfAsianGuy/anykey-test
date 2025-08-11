import java.util.Scanner;

public class PalindromeChecker {

    public static String isPalindrome(String str) {
        if (str == null) {
            return "Введенная фраза НЕ ЯВЛЯЕТСЯ палиндромом";
        }

        String cleanStr = str.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase();
        int left = 0;
        int right = cleanStr.length() - 1;

        while (left < right) {
            if (cleanStr.charAt(left) != cleanStr.charAt(right)) {
                return "Введенная фраза НЕ ЯВЛЯЕТСЯ палиндромом";
            }
            left++;
            right--;
        }
        return "Введенная фраза ЯВЛЯЕТСЯ палиндромом";
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("Программа для проверки палиндромов. Для выхода введите 'exit'");

        while (true) {
            System.out.print("\nВведите фразу: ");
            input = scanner.nextLine();
            isPalindrome(input);

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Программа завершена");
                break;
            }
            System.out.println(isPalindrome(input));
        }
        scanner.close();
    }
}