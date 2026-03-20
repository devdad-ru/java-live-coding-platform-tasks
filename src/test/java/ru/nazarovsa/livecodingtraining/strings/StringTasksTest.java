package ru.nazarovsa.livecodingtraining.strings;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StringTasksTest {

    @Test
    void duplicateCount_ReturnsValidResult() {
        assertThat(StringTasks.duplicateCount("")).isZero();
        assertThat(StringTasks.duplicateCount("abcde")).isZero();
        assertThat(StringTasks.duplicateCount("aabbcde")).isEqualTo(2);
        assertThat(StringTasks.duplicateCount("aabBcde")).isEqualTo(2);
        assertThat(StringTasks.duplicateCount("Indivisibility")).isEqualTo(1);
        assertThat(StringTasks.duplicateCount("Indivisibilities")).isEqualTo(2);
        assertThat(StringTasks.duplicateCount("aA11")).isEqualTo(2);
        assertThat(StringTasks.duplicateCount("ABBA")).isEqualTo(2);
    }

    @Test
    void validParentheses_Returns_True() {
        assertThat(StringTasks.validParentheses("")).isTrue();
        assertThat(StringTasks.validParentheses("()")).isTrue();
        assertThat(StringTasks.validParentheses("((()))")).isTrue();
        assertThat(StringTasks.validParentheses("()()()")).isTrue();
        assertThat(StringTasks.validParentheses("(()())()")).isTrue();
        assertThat(StringTasks.validParentheses("()(())((()))(())()"))
            .isTrue();
    }

    @Test
    void validParentheses_Returns_False() {
        assertThat(StringTasks.validParentheses(")(")).isFalse();
        assertThat(StringTasks.validParentheses("()()(")).isFalse();
        assertThat(StringTasks.validParentheses("((())")).isFalse();
        assertThat(StringTasks.validParentheses("())(()")).isFalse();
        assertThat(StringTasks.validParentheses(")")).isFalse();
    }

    @Test
    void areAnagrams_ReturnsTrue_WhenStringsAreAnagrams() {
        assertThat(StringTasks.areAnagrams("listen", "silent")).isTrue();
        assertThat(StringTasks.areAnagrams("elbow", "below")).isTrue();
        assertThat(StringTasks.areAnagrams("study", "dusty")).isTrue();
        assertThat(StringTasks.areAnagrams("a gentleman", "elegant man")).isTrue();
        assertThat(StringTasks.areAnagrams("", "")).isTrue();
    }

    @Test
    void areAnagrams_ReturnsFalse_WhenStringsAreNotAnagrams() {
        assertThat(StringTasks.areAnagrams("hello", "bello")).isFalse();
        assertThat(StringTasks.areAnagrams("Hello", "hello")).isFalse();
        assertThat(StringTasks.areAnagrams("conversation", "voices rant on")).isFalse();
        assertThat(StringTasks.areAnagrams("abc", "def")).isFalse();
        assertThat(StringTasks.areAnagrams("aab", "abb")).isFalse();
        assertThat(StringTasks.areAnagrams("Astronomer", "Moon starer")).isFalse();
    }

    @Test
    void rleCompress_VariousInputScenarios_ReturnsCorrectCompression() {
        assertThat(StringTasks.rleCompress("AAAAABBBBCCDDDOEEEF")).isEqualTo("A5B4C2D3O1E3F1");
        assertThat(StringTasks.rleCompress("")).isEmpty();
        assertThat(StringTasks.rleCompress("A")).isEqualTo("A1");
        assertThat(StringTasks.rleCompress("AAAAAAA")).isEqualTo("A7");
        assertThat(StringTasks.rleCompress("ABCDEF")).isEqualTo("A1B1C1D1E1F1");
        assertThat(StringTasks.rleCompress("AABBCCDD")).isEqualTo("A2B2C2D2");
        assertThat(StringTasks.rleCompress("ABABABAB")).isEqualTo("A1B1A1B1A1B1A1B1");
        assertThat(StringTasks.rleCompress("AAABBBAAACCCAAA")).isEqualTo("A3B3A3C3A3");
        assertThat(StringTasks.rleCompress("AAAaaBBBbbbCCC")).isEqualTo("A3a2B3b3C3");
        assertThat(StringTasks.rleCompress("ZYX")).isEqualTo("Z1Y1X1");
        assertThat(StringTasks.rleCompress("AAAAAAAAAABAAAAA")).isEqualTo("A10B1A5");
    }

    @Test
    void maxUniqueStringLength_ReturnsCorrectLength() {
        assertThat(StringTasks.maxUniqueStringLength("")).isZero();
        assertThat(StringTasks.maxUniqueStringLength("аааобагдааа")).isEqualTo(5);
        assertThat(StringTasks.maxUniqueStringLength("абвадга")).isEqualTo(5);
        assertThat(StringTasks.maxUniqueStringLength("абвгдеж")).isEqualTo(7);
        assertThat(StringTasks.maxUniqueStringLength("ааааааа")).isEqualTo(1);
    }
}
