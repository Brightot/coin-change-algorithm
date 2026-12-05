package coinchange;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoinChangeTest {

    @Test
    void testNormalCoinChange() {
        int[] denominations = {1, 2, 5, 10, 20, 50};

        int[] result = CoinChange.makeChange(denominations, 87);

        assertArrayEquals(new int[]{50, 20, 10, 5, 2}, result);
    }

    @Test
    void testGreedyDoesNotFindOptimalSolution() {
        int[] denominations = {1, 3, 4};

        int[] result = CoinChange.makeChange(denominations, 6);

        assertArrayEquals(new int[]{4, 1, 1}, result);
        assertEquals(3, result.length);
    }

    @Test
    void testZeroAmount() {
        int[] denominations = {1, 2, 5};

        int[] result = CoinChange.makeChange(denominations, 0);

        assertArrayEquals(new int[]{}, result);
    }

    @Test
    void testImpossibleAmount() {
        int[] denominations = {2, 4};

        int[] result = CoinChange.makeChange(denominations, 3);

        assertNull(result);
    }

    @Test
    void testNegativeAmount() {
        int[] denominations = {1, 2, 5};

        assertThrows(IllegalArgumentException.class,
                () -> CoinChange.makeChange(denominations, -5));
    }

    @Test
    void testEmptyDenominations() {
        int[] denominations = {};

        assertThrows(IllegalArgumentException.class,
                () -> CoinChange.makeChange(denominations, 10));
    }

    @Test
    void testZeroDenomination() {
        int[] denominations = {1, 0, 5};

        assertThrows(IllegalArgumentException.class,
                () -> CoinChange.makeChange(denominations, 10));
    }

    @Test
    void testNegativeDenomination() {
        int[] denominations = {1, -2, 5};

        assertThrows(IllegalArgumentException.class,
                () -> CoinChange.makeChange(denominations, 10));
    }

    @Test
    void testOriginalDenominationsRemainUnchanged() {
        int[] denominations = {5, 1, 10, 2};
        int[] original = {5, 1, 10, 2};

        CoinChange.makeChange(denominations, 18);

        assertArrayEquals(original, denominations);
    }
}
