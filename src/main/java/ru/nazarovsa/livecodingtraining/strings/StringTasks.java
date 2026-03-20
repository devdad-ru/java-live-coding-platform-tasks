package ru.nazarovsa.livecodingtraining.strings;

import lombok.experimental.UtilityClass;

/**
 * Задачи для работы со строками
 */
@UtilityClass
public class StringTasks {

    /**
     * Задача 2. Duplicate Count
     * Входная строка содержит латинские символы в верхнем и(или) нижнем регистре.
     * Метод возвращает количество символов, встречающихся более одного раза. Сравнение должно быть не чувствительно к регистру.
     * "abcde" -> 0 # нет символов встречающихся более одного раза
     * "aabbcde" -> 2 # 'a' и 'b'
     * "aabBcde" -> 2 # 'a' и 'b' встречается дважды (`b` и `B`)
     * "indivisibility" -> 1 # 'i' встречается 6 раз
     * "Indivisibilities" -> 2 # 'i' встречается 7 раз и 's' встречается дважды
     * "aA11" -> 2 # 'a' и '1'
     * "ABBA" -> 2 # 'A' и 'B' оба встречаются дважды
     */
    public static int duplicateCount(String str) {
        throw new UnsupportedOperationException("Реализуй метод");
    }

    /**
     * Задача 3. Valid Parentheses
     * Метод принимает на вход строку, состоящую из символов '(' и ')'. Метод должен вернуть true, если порядок скобок верен. В противном случае false.
     * "()"              =>  true
     * ")(()))"          =>  false
     * "("               =>  false
     * "(())((()())())"  =>  true
     */
    public static boolean validParentheses(String str) {
        throw new UnsupportedOperationException("Реализуй метод");
    }

    /**
     * Задача 5. Are Anagrams
     * Проверяет, можно ли переставить символы одной строки так, чтобы получить другую строку.
     *
     * Две строки являются анаграммами, если они содержат одинаковые символы с одинаковой частотой,
     * но возможно в другом порядке. Сравнение должно быть чувствительно к регистру.
     * Пробелы и знаки препинания учитываются как обычные символы.
     *
     * Примеры:
     * ("listen", "silent") -> true
     * ("elbow", "below") -> true
     * ("hello", "bello") -> false (разные символы)
     * ("Hello", "hello") -> false (разный регистр)
     * ("a gentleman", "elegant man") -> true (пробелы тоже учитываются)
     * ("", "") -> true (две пустые строки)
     * ("aab", "abb") -> false (разная частота символов)
     *
     * @param str1 Первая строка
     * @param str2 Вторая строка
     * @return true, если строки являются анаграммами, иначе false
     */
    public static boolean areAnagrams(String str1, String str2) {
        throw new UnsupportedOperationException("Реализуй метод");
    }

    /**
     * Задача 7. RLE Compress
     * Дан массив символов - буквы английского алфавита. Символы часто повторяются - один символ подряд несколько раз.
     * Нужно реализовать RLE сжатие - писать символ в output только один раз, а следом за ним - число повторений.
     *
     * Пример:
     *
     * Input: AAAAABBBBCCDDDOEEEF
     * Output: A5B4C2D3O1E3F1
     */
    public static String rleCompress(String input) {
        throw new UnsupportedOperationException("Реализуй метод");
    }

    /**
     * Задача 9. Max Unique String Length
     * Вернуть максимальную длину уникальной подстроки.
     */
    public static int maxUniqueStringLength(String str) {
        throw new UnsupportedOperationException("Реализуй метод");
    }
}
