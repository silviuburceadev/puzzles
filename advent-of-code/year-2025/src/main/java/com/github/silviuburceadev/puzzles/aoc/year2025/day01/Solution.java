package com.github.silviuburceadev.puzzles.aoc.year2025.day01;

import java.util.List;

public final class Solution {

    private static final long CLOCK_SIZE = 100;
    private static final long START = 50;
    private static final long TARGET = 0;

    public long getPassword(List<Rotation> rotations) {
        long zeros = 0;
        long current = START;

        for (Rotation rotation: rotations) {
            current = current + rotation.getValue() % CLOCK_SIZE;
            if (current % CLOCK_SIZE == TARGET) zeros++;
        }

        return zeros;
    }

    public long getEnhancedPassword(List<Rotation> rotations) {
        long zeros = 0;
        long current = START;

        for (Rotation rotation: rotations) {
            zeros += rotation.distance() / CLOCK_SIZE;
            var distance = rotation.distance() % CLOCK_SIZE;

            // TODO find a smarter way for this part
            for (var i = 0; i < distance; i++) {
                current += (rotation.direction() == Direction.L ? -1 : 1);

                if (current < 0) current = CLOCK_SIZE - 1;
                if (current == CLOCK_SIZE) current = 0;
                if (current % CLOCK_SIZE == TARGET) zeros++;
            }
        }

        return zeros;
    }
}
