package com.example.pit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GraderTest {

    @Test
    void gradesAreAssigned() {
        assertEquals('A', Grader.grade(95));
        assertEquals('B', Grader.grade(80));
        assertEquals('C', Grader.grade(60));
        assertEquals('F', Grader.grade(10));
    }

    @Test
    void boundariesAreCorrect() {
        assertEquals('A', Grader.grade(90));
        assertEquals('B', Grader.grade(75));
        assertEquals('C', Grader.grade(50));
        assertEquals('F', Grader.grade(49));
    }

    @Test
    void outOfRangeThrows() {
        assertThrows(IllegalArgumentException.class, () -> Grader.grade(-1));
        assertThrows(IllegalArgumentException.class, () -> Grader.grade(101));
    }
}
