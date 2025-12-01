package com.github.silviuburceadev.puzzles.aoc.year2025.day01;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static com.github.silviuburceadev.puzzles.aoc.year2025.day01.Rotation.toRotation;
import static org.assertj.core.api.Assertions.assertThat;

class SolutionTest {

    private static final Solution SOLUTION = new Solution();

    @ParameterizedTest
    @MethodSource("getPasswordSource")
    void getPassword(List<Rotation> rotations, long expected) {
        // when
        var actual = SOLUTION.getPassword(rotations);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    private static Stream<Arguments> getPasswordSource() {
        return Stream.<Arguments>builder()
                .add(Arguments.of(List.of(
                        toRotation("L68"),
                        toRotation("L30"),
                        toRotation("R48"),
                        toRotation("L5"),
                        toRotation("R60"),
                        toRotation("L55"),
                        toRotation("L1"),
                        toRotation("L99"),
                        toRotation("R14"),
                        toRotation("L82")
                ), 3))
                .build();
    }

    @ParameterizedTest
    @MethodSource("getEnhancedPasswordSource")
    void getEnhancedPassword(List<Rotation> rotations, long expected) {
        // when
        var actual = SOLUTION.getEnhancedPassword(rotations);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    private static Stream<Arguments> getEnhancedPasswordSource() {
        return Stream.<Arguments>builder()
                .add(Arguments.of(List.of(
                        toRotation("L68"),
                        toRotation("L30"),
                        toRotation("R48"),
                        toRotation("L5"),
                        toRotation("R60"),
                        toRotation("L55"),
                        toRotation("L1"),
                        toRotation("L99"),
                        toRotation("R14"),
                        toRotation("L82")
                ), 6))
                .build();
    }
}
