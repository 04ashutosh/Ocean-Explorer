// FILE: src/test/java/com/oceanexplorer/domain/model/PositionTest.java
package com.oceanexplorer.domain.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class PositionTest {

    @Test
    void translate_shouldReturnNewPositionWithCorrectCoordinates() {
        Position p1 = new Position(5, 5);
        Position p2 = p1.translate(2, -3);

        assertThat(p2.getX()).isEqualTo(7);
        assertThat(p2.getY()).isEqualTo(2);
        assertThat(p1.getX()).isEqualTo(5); // Ensure immutability
        assertThat(p1.getY()).isEqualTo(5);
    }

    @Test
    void equalsAndHashCode_shouldAdhereToContract() {
        Position p1 = new Position(1, 2);
        Position p2 = new Position(1, 2);
        Position p3 = new Position(2, 1);

        assertThat(p1).isEqualTo(p2);
        assertThat(p1.hashCode()).isEqualTo(p2.hashCode());
        assertThat(p1).isNotEqualTo(p3);
        assertThat(p1.hashCode()).isNotEqualTo(p3.hashCode());
    }

    @Test
    void toString_shouldFormatCorrectly() {
        Position p = new Position(3, 4);
        assertThat(p.toString()).isEqualTo("(3,4)");
    }
}
