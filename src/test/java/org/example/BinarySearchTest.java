package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTest {

    @Test
    @DisplayName("T_empty: empty array (0 loops) — covers left@5->8, right@6->8 (p-uses)")
    void T_empty() {
        int[] arr = {};
        assertEquals(-1, BinarySearch.binarySearch(arr, 5));
    }

    @Test
    @DisplayName("T_found_once: single element found (1 loop) — covers mid@9->10/11, params->arr/target")
    void T_found_once() {
        int[] arr = {5};
        assertEquals(0, BinarySearch.binarySearch(arr, 5));
    }

    @Test
    @DisplayName("T_found_left: find leftmost (>=2 loops) — covers mid@9->12/13 and left@13->8")
    void T_found_left() {
        int[] arr = {1, 3, 5, 7, 9};

        assertTimeoutPreemptively(Duration.ofMillis(200), () -> {
            assertEquals(0, BinarySearch.binarySearch(arr, 1));
        });

    }
    @Test
    @DisplayName("T_shift_right")
    void T_shift_right() {
        int[] arr = {1, 3, 5, 7, 9};
        assertTimeoutPreemptively(Duration.ofMillis(200), () -> {
            assertEquals(4, BinarySearch.binarySearch(arr, 9));
        });
    }

    @Test
    @DisplayName("T_not_found")
    void T_not_found() {
        int[] arr = {1, 3, 5, 7, 9};

        assertTimeoutPreemptively(Duration.ofMillis(200), () -> {
            assertEquals(-1, BinarySearch.binarySearch(arr, 10));
        });
    }

    @Test
    void T_mid_plus_one_case() {
        int[] arr = {1, 2, 3, 4, 5};

        assertTimeoutPreemptively(Duration.ofMillis(200), () -> {
            assertEquals(3, BinarySearch.binarySearch(arr, 4));
        });
    }

}
