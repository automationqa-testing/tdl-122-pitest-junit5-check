package com.example.pit;

public final class Grader {

    private Grader() {
    }

    public static char grade(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("score out of range");
        }
        if (score >= 90) {
            return 'A';
        }
        if (score >= 75) {
            return 'B';
        }
        if (score >= 50) {
            return 'C';
        }
        return 'F';
    }
}
