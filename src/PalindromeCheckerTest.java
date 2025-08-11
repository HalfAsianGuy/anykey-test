import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PalindromeCheckerTest {

    @Test
    public void testStandardPalindrome() {
        String result = PalindromeChecker.isPalindrome("radar"); // Стандартный палиндром
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testPalindromeWithSpaces() {
        String result = PalindromeChecker.isPalindrome("А роза упала на лапу Азора"); // Палиндром с пробелами
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testPalindromeMixedCase() {
        String result = PalindromeChecker.isPalindrome("Madam"); // Разный регистр
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testNonPalindrome() {
        String result = PalindromeChecker.isPalindrome("Hello"); // Не палиндром
        assertEquals("Введенная фраза НЕ ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testSingleCharacter() {
        String result = PalindromeChecker.isPalindrome("a"); // Один символ
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testEmptyString() {
        String result = PalindromeChecker.isPalindrome(""); // Пустая строка
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testNullInput() {
        String result = PalindromeChecker.isPalindrome(null); // null-ввод
        assertEquals("Введенная фраза НЕ ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testPalindromeWithSpecialChars() {
        String result = PalindromeChecker.isPalindrome("Was it a car or a cat I saw?"); // Спецсимволы
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }

    @Test
    public void testNumbersPalindrome() {
        String result = PalindromeChecker.isPalindrome("12321"); // Числовой палиндром
        assertEquals("Введенная фраза ЯВЛЯЕТСЯ палиндромом", result);
    }
}