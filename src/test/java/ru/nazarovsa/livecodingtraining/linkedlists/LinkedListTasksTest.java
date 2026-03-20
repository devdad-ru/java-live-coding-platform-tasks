package ru.nazarovsa.livecodingtraining.linkedlists;

import org.junit.jupiter.api.Test;
import ru.nazarovsa.livecodingtraining.linkedlists.infrastructure.Node;

import static org.assertj.core.api.Assertions.assertThat;

class LinkedListTasksTest {

    @Test
    void iterativeReverse_ThreeElements_ReturnsHeadOfReversed() {
        var list = Node.fromArray(new int[]{0, 1, 2});
        var expected = Node.fromArray(new int[]{2, 1, 0});
        var reversedHead = LinkedListTasks.iterativeReverse(list);
        assertThat(reversedHead.toArray()).containsExactly(expected.toArray());
    }
}
