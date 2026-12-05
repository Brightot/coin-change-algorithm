package coinchange;

import java.util.Arrays;

public class CoinChange {

    public static int[] makeChange(int[] denominations, int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (denominations == null || denominations.length == 0) {
            throw new IllegalArgumentException("Denominations cannot be empty");
        }

        int[] coins = Arrays.copyOf(denominations, denominations.length);

        Arrays.sort(coins);

        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Coins must be positive");
            }
        }

        int smallestCoin = coins[0];
        int[] selectedCoins = new int[amount / smallestCoin];
        int count = 0;
        int remaining = amount;

        for (int i = coins.length - 1; i >= 0; i--) {

            while (remaining >= coins[i]) {

                selectedCoins[count] = coins[i];
                count++;

                remaining -= coins[i];
            }
        }

        if (remaining != 0) {
            return null;
        }

        return Arrays.copyOf(selectedCoins, count);
    }

    public static void main(String[] args) {

        System.out.println("Greedy Coin Change Algorithm");

        int[] denominations = {1, 2, 5, 10, 20, 50};
        int amount = 87;

        int[] result = makeChange(denominations, amount);

        if (result == null) {
            System.out.println("Exact change cannot be made.");
        } else {
            System.out.println("Target amount: " + amount);
            System.out.println("Coins selected: " + Arrays.toString(result));
            System.out.println("Total coins: " + result.length);
        }
    }
}
