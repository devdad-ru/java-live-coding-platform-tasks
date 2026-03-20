package ru.nazarovsa.livecodingtraining.arrays;

import org.junit.jupiter.api.Test;

import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

class ArrayTasksTest {

    @Test
    void moveZeroes_ReturnsValidResult() {
        assertThat(ArrayTasks.moveZeroes(new int[]{1, 2, 0, 1, 0, 1, 0, 3, 0, 1}))
                .containsExactly(1, 2, 1, 1, 3, 1, 0, 0, 0, 0);
        assertThat(ArrayTasks.moveZeroes(new int[]{1, 2, 3, 0}))
                .containsExactly(1, 2, 3, 0);
        assertThat(ArrayTasks.moveZeroes(new int[]{0, 1, 2, 3}))
                .containsExactly(1, 2, 3, 0);
    }

    @Test
    void findMissingNumber_ReturnsValidResult() {
        // Базовые случаи
        assertThat(ArrayTasks.findMissingNumber(new int[]{3, 0, 1})).isEqualTo(2);
        assertThat(ArrayTasks.findMissingNumber(new int[]{0, 1})).isEqualTo(2);
        assertThat(ArrayTasks.findMissingNumber(new int[]{1})).isZero();

        // Пропущено число в середине
        assertThat(ArrayTasks.findMissingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})).isEqualTo(8);
        assertThat(ArrayTasks.findMissingNumber(new int[]{0, 1, 2, 4, 5})).isEqualTo(3);

        // Пропущено первое число
        assertThat(ArrayTasks.findMissingNumber(new int[]{3, 1, 2})).isZero();

        // Пропущено последнее число
        assertThat(ArrayTasks.findMissingNumber(new int[]{0, 1, 2, 3})).isEqualTo(4);
        assertThat(ArrayTasks.findMissingNumber(new int[]{2, 0, 1})).isEqualTo(3);

        // Большой массив
        assertThat(ArrayTasks.findMissingNumber(
                IntStream.range(0, 100).filter(x -> x != 50).toArray())).isEqualTo(50);

        // Минимальный случай
        assertThat(ArrayTasks.findMissingNumber(new int[]{0})).isEqualTo(1);

        // Массив с одним элементом - пропущен 0
        assertThat(ArrayTasks.findMissingNumber(new int[]{1})).isZero();

        // Отсортированный массив с пропуском в конце
        assertThat(ArrayTasks.findMissingNumber(new int[]{0, 1, 2, 3, 4})).isEqualTo(5);

        // Обратно отсортированный массив
        assertThat(ArrayTasks.findMissingNumber(new int[]{4, 3, 1, 0})).isEqualTo(2);
    }

    @Test
    void twoSum_ReturnsValidResult() {
        assertThat(ArrayTasks.twoSum(new int[]{2, 7, 11, 15}, 9))
                .containsExactly(0, 1);
        assertThat(ArrayTasks.twoSum(new int[]{2, 3, 4}, 6))
                .containsExactly(0, 2);
        assertThat(ArrayTasks.twoSum(new int[]{-1, 0}, -1))
                .containsExactly(0, 1);
    }

    @Test
    void findEvenIndex_ReturnsValidResult() {
        assertThat(ArrayTasks.findEvenIndex(new int[]{1, 2, 3, 4, 3, 2, 1})).isEqualTo(3);
        assertThat(ArrayTasks.findEvenIndex(new int[]{1, 100, 50, -51, 1, 1})).isEqualTo(1);
        assertThat(ArrayTasks.findEvenIndex(new int[]{1, 2, 3, 4, 5, 6})).isEqualTo(-1);
        assertThat(ArrayTasks.findEvenIndex(new int[]{20, 10, 30, 10, 10, 15, 35})).isEqualTo(3);
        assertThat(ArrayTasks.findEvenIndex(new int[]{})).isEqualTo(-1);
    }

    @Test
    void mergeIntervals_ReturnsValidResult() {
        // Базовые тесты
        var result1 = ArrayTasks.mergeIntervals(new int[][]{
                {1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        });
        assertThat(result1).isDeepEqualTo(new int[][]{
                {1, 6},
                {8, 10},
                {15, 18}
        });

        // Перекрытие на границе
        var result2 = ArrayTasks.mergeIntervals(new int[][]{
                {1, 4},
                {4, 5}
        });
        assertThat(result2).isDeepEqualTo(new int[][]{
                {1, 5}
        });

        // Без перекрытий
        var result3 = ArrayTasks.mergeIntervals(new int[][]{
                {1, 4},
                {5, 6}
        });
        assertThat(result3).isDeepEqualTo(new int[][]{
                {1, 4},
                {5, 6}
        });

        // Полное включение одного интервала в другой
        var result4 = ArrayTasks.mergeIntervals(new int[][]{
                {1, 4},
                {2, 3}
        });
        assertThat(result4).isDeepEqualTo(new int[][]{
                {1, 4}
        });

        // Несортированные интервалы на входе
        var result5 = ArrayTasks.mergeIntervals(new int[][]{
                {2, 6},
                {1, 3},
                {15, 18},
                {8, 10}
        });
        assertThat(result5).isDeepEqualTo(new int[][]{
                {1, 6},
                {8, 10},
                {15, 18}
        });

        // Один интервал
        var result6 = ArrayTasks.mergeIntervals(new int[][]{
                {1, 5}
        });
        assertThat(result6).isDeepEqualTo(new int[][]{
                {1, 5}
        });

        // Пустой массив
        var result7 = ArrayTasks.mergeIntervals(new int[][]{});
        assertThat(result7).isDeepEqualTo(new int[][]{});

        // Множественные перекрытия
        var result8 = ArrayTasks.mergeIntervals(new int[][]{
                {1, 10},
                {2, 5},
                {3, 7},
                {6, 8},
                {9, 12}
        });
        assertThat(result8).isDeepEqualTo(new int[][]{
                {1, 12}
        });
    }
}
