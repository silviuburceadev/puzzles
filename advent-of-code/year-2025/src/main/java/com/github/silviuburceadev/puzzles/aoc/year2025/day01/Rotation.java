package com.github.silviuburceadev.puzzles.aoc.year2025.day01;

public record Rotation(Direction direction, long distance) {

    static Rotation toRotation(String input) {
        var direction = input.charAt(0) == 'L' ? Direction.L : Direction.R;
        var distance = Long.parseLong(input.substring(1));

        return new Rotation(direction, distance);
    }

    public long getValue() {
        return switch (direction) {
            case L -> -distance;
            case R -> distance;
        };
    }

    @Override
    public String toString() {
        return direction.name() + distance;
    }
}
